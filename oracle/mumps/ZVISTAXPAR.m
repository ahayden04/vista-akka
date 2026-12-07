ZVISTAXPAR ; Full XPAR (^XTV(8989.5), ^XTV(8989.51)), ^ORD(100.98), ^DIC(49) exporter + live oracle probe
 Q
 ;
RUN(OUTFILE) ; Export ALL populated XPAR values (incl. multi-instance & WP), definitions, ORD(100.98), DIC(49)
 N U S U="^"
 I $G(OUTFILE)="" S OUTFILE="/tmp/dd_extract/va_east_xpar.tsv"
 O OUTFILE:(NEWVERSION:STREAM:NOWRAP)
 U OUTFILE
 W "global",$C(9),"ien",$C(9),"node",$C(9),"val",!
 N C1,C2,C3,C4,C5
 S C1=$$DUMPXTV5()
 S C2=$$DUMPXTV51()
 S C3=$$DUMPALL("^ORD(100.98,","ORD10098")
 S C4=$$DUMPALL("^DIC(49,","DIC49")
 S C5=$$DUMPALL("^XTV(8989.3,","XTV89893")
 C OUTFILE
 U $P
 W "XPAR_EXPORT_DONE:",OUTFILE," XTV89895=",C1," XTV898951=",C2," ORD10098=",C3," DIC49=",C4," XTV89893=",C5,!
 Q
 ;
DUMPXTV5() ; Dump ALL ^XTV(8989.5,IEN) including 0, 1, and ALL WP lines 2,N,0
 N IEN,CNT,N0,N1,WP,WVAL
 S IEN=0,CNT=0
 F  S IEN=$O(^XTV(8989.5,IEN)) Q:+IEN=0  D
 . S CNT=CNT+1
 . S N0=$G(^XTV(8989.5,IEN,0))
 . I N0'="" W "XTV89895",$C(9),IEN,$C(9),"0",$C(9),$$CLEAN(N0),!
 . S N1=$G(^XTV(8989.5,IEN,1))
 . I N1'="" W "XTV89895",$C(9),IEN,$C(9),"1",$C(9),$$CLEAN(N1),!
 . I $D(^XTV(8989.5,IEN,2))>1 D
 . . S WP=0
 . . F  S WP=$O(^XTV(8989.5,IEN,2,WP)) Q:+WP=0  D
 . . . S WVAL=$G(^XTV(8989.5,IEN,2,WP,0))
 . . . W "XTV89895",$C(9),IEN,$C(9),"2:"_WP,$C(9),$$CLEAN(WVAL),!
 Q CNT
 ;
DUMPXTV51() ; Dump ALL ^XTV(8989.51,IEN) including 0, 1, 6, and ALL precedence entries 30,N,0
 N IEN,CNT,SUB,VAL,S2,V2
 S IEN=0,CNT=0
 F  S IEN=$O(^XTV(8989.51,IEN)) Q:+IEN=0  D
 . S CNT=CNT+1
 . F SUB=0,1,6 D
 . . S VAL=$G(^XTV(8989.51,IEN,SUB))
 . . I VAL'="" W "XTV898951",$C(9),IEN,$C(9),SUB,$C(9),$$CLEAN(VAL),!
 . I $D(^XTV(8989.51,IEN,30))>1 D
 . . S S2=0
 . . F  S S2=$O(^XTV(8989.51,IEN,30,S2)) Q:+S2=0  D
 . . . S V2=$G(^XTV(8989.51,IEN,30,S2,0))
 . . . I V2'="" W "XTV898951",$C(9),IEN,$C(9),"30:"_S2,$C(9),$$CLEAN(V2),!
 Q CNT
 ;
DUMPALL(ROOT,GNAME) ; Dump ALL numeric IENs and subnodes without cap
 N $ETRAP S $ETRAP="S $ECODE="""" Q 0"
 N IEN,CNT,REF,SUB,VAL,S2,V2
 S IEN=0,CNT=0
 S REF=ROOT_"0)"
 I $D(@REF)#2 W GNAME,$C(9),"0",$C(9),"0",$C(9),$$CLEAN(@REF),!
 F  S REF=ROOT_"IEN)",IEN=$O(@REF) Q:+IEN=0  D
 . S CNT=CNT+1
 . S SUB=""
 . F  S REF=ROOT_"IEN,SUB)",SUB=$O(@REF) Q:SUB=""  D
 . . S REF=ROOT_"IEN,SUB)"
 . . I $D(@REF)#2 S VAL=@REF I VAL'="" W GNAME,$C(9),IEN,$C(9),SUB,$C(9),$$CLEAN(VAL),!
 . . I $D(@REF)>1 D
 . . . S S2=0
 . . . F  S REF=ROOT_"IEN,SUB,S2)",S2=$O(@REF) Q:+S2=0  D
 . . . . S REF=ROOT_"IEN,SUB,S2,0)"
 . . . . I $D(@REF)#2 S V2=@REF I V2'="" W GNAME,$C(9),IEN,$C(9),SUB_":"_S2,$C(9),$$CLEAN(V2),!
 Q CNT
 ;
PROBE ; Print live $$GET^XPAR / GETLST^XPAR / GETWP^XPAR ground truth on va-east
 N U S U="^" D DT^DICRW S DUZ=1,DUZ(0)="@",DUZ(2)=500
 W "SYS_ENT=",$$KSP^XUPARAM("WHERE")," INST=",$$KSP^XUPARAM("INST"),!
 N PNAME,PIEN,VAL,CNT,LST,ERR,I,WP
 F PFX="ORAM","ORB","ORACCESS","SD" D
 . S PNAME=PFX,CNT=0
 . F  S PNAME=$O(^XTV(8989.51,"B",PNAME)) Q:PNAME=""!($E(PNAME,1,$L(PFX))'=PFX)  D
 . . S VAL=$$GET^XPAR("ALL",PNAME,1,"I")
 . . I VAL'="",CNT<8 S CNT=CNT+1 W "GET|ALL|",PNAME,"|1|I => ",VAL,!
 . . K LST,ERR D GETLST^XPAR(.LST,"ALL",PNAME,"I",.ERR)
 . . I $G(LST)>1,CNT<12 S CNT=CNT+1 W "LST|ALL|",PNAME,"|count=",$G(LST),"|first=",$G(LST(1)),"|second=",$G(LST(2)),!
 ; Also probe WP parameters
 S PNAME="",CNT=0
 F  S PNAME=$O(^XTV(8989.51,"B",PNAME)) Q:PNAME=""!(CNT>4)  D
 . S PIEN=$O(^XTV(8989.51,"B",PNAME,0)) Q:'PIEN
 . I $P($G(^XTV(8989.51,PIEN,1)),U,1)="W" D
 . . K WP,ERR D GETWP^XPAR(.WP,"ALL",PNAME,1,.ERR)
 . . I $O(WP(0))>0 S CNT=CNT+1 W "WP|ALL|",PNAME,"|1|line1=",$G(WP(1,0)),!
 Q
 ;
 ;
VERIFY ; Print exact live oracle expectations for VistaKernelLibTest
 N U S U="^" D DT^DICRW S DUZ=1,DUZ(0)="@",DUZ(2)=500
 W "ORACCESS EHRACTIVE=",$$GET^XPAR("ALL","ORACCESS EHRACTIVE",1,"I"),!
 W "ORAM CBC QUICK ORDER=",$$GET^XPAR("ALL","ORAM CBC QUICK ORDER",1,"I"),!
 W "ORB ERASE ALL=",$$GET^XPAR("ALL","ORB ERASE ALL",1,"I"),!
 W "ORB PROCESSING FLAG(3)=",$$GET^XPAR("ALL","ORB PROCESSING FLAG",3,"I"),!
 W "ORB URGENCY(3)=",$$GET^XPAR("ALL","ORB URGENCY",3,"I"),!
 W "SDMH NO SHOW DAYS=",$$GET^XPAR("ALL","SDMH NO SHOW DAYS",1,"I"),!
 W "SDSC SITE PARAMETER=",$$GET^XPAR("ALL","SDSC SITE PARAMETER",1,"I"),!
 N L,E D GETLST^XPAR(.L,"ALL","SDEC PRIMARY CARE STOP CODES","Q",.E)
 W "LST_SDEC_PC=",$G(L),"|",$G(L(1)),"|",$G(L(2)),"|",$G(L(3)),!
 N W,E2 D GETWP^XPAR(.W,"ALL","DENTV TP NOTE SEQUENCE",1,.E2)
 W "WP_DENTV=",$G(W(1,0)),"|",$G(W(2,0)),"|",$G(W(3,0)),!
 ; Precedence check: PKG vs SYS vs ALL on ORB URGENCY(3)
 W "ORB_URG_3_PKG=",$$GET^XPAR("PKG","ORB URGENCY",3,"I"),!
 W "ORB_URG_3_SYS=",$$GET^XPAR("SYS","ORB URGENCY",3,"I"),!
 W "ORB_URG_3_USR=",$$GET^XPAR("USR","ORB URGENCY",3,"I"),!
 Q
 ;
CLEAN(X) ;
 Q $TR($G(X),$C(9,10,13),"   ")
