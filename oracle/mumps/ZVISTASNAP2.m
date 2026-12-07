ZVISTASNAP2 ; Auto-discovered full VistA global & ^XTV(8989.5) parameter exporter
 ; Reads discovered_globals.txt and dumps all referenced FileMan globals + subnodes safely
 Q
 ;
RUN(LISTFILE,OUTFILE) ;
 N U,LINE,GROOT,CNT,DONE
 S U="^"
 I $G(LISTFILE)="" S LISTFILE="/tmp/dd_extract/discovered_globals.txt"
 I $G(OUTFILE)="" S OUTFILE="/tmp/dd_extract/va_east_globals_full.tsv"
 O OUTFILE:(NEWVERSION:STREAM:NOWRAP)
 U OUTFILE
 W "global",$C(9),"ien",$C(9),"node",$C(9),"val",!
 ; Always export key ^XTV(8989.5) parameters (XPAR) & ^XTV(8989.51) definitions first (up to 600)
 D DUMPONE("^XTV(8989.5,",600)
 D DUMPONE("^XTV(8989.51,",400)
 D DUMPONE("^DPT(",100)
 D DUMPONE("^VA(200,",120)
 D DUMPONE("^SC(",150)
 D DUMPONE("^ORD(100.98,",150)
 D DUMPONE("^ORD(101.41,",200)
 D DUMPONE("^ORD(101.43,",200)
 D DUMPONE("^OR(100,",150)
 D DUMPONE("^GMR(120.8,",100)
 D DUMPONE("^GMR(120.5,",120)
 D DUMPONE("^GMR(123,",120)
 D DUMPONE("^GMR(123.5,",120)
 D DUMPONE("^LR(",100)
 D DUMPONE("^LAB(60,",150)
 D DUMPONE("^PSRX(",100)
 D DUMPONE("^TIU(8925,",120)
 D DUMPONE("^TIU(8925.1,",200)
 D DUMPONE("^MAG(2005,",100)
 D DUMPONE("^MAG(2006.1,",60)
 D DUMPONE("^SD(409.61,",100)
 D DUMPONE("^SD(403.5,",100)
 D DUMPONE("^SDEC(409.831,",120)
 D DUMPONE("^YTT(601.71,",150)
 D DUMPONE("^RMPR(660,",100)
 D DUMPONE("^DIC(4,",100)
 D DUMPONE("^DIC(42,",100)
 D DUMPONE("^DIC(49,",120)
 D DUMPONE("^DIC(31,",120)
 D DUMPONE("^DG(40.8,",60)
 D DUMPONE("^DG(391,",60)
 ; Now iterate all auto-discovered globals from 2-hop call-graph scan (top 180 globals)
 S DONE("^XTV(8989.5,")=1,DONE("^XTV(8989.51,")=1,DONE("^DPT(")=1,DONE("^VA(200,")=1
 S DONE("^SC(")=1,DONE("^ORD(100.98,")=1,DONE("^ORD(101.41,")=1,DONE("^ORD(101.43,")=1
 S DONE("^OR(100,")=1,DONE("^GMR(120.8,")=1,DONE("^GMR(120.5,")=1,DONE("^GMR(123,")=1
 S DONE("^GMR(123.5,")=1,DONE("^LR(")=1,DONE("^LAB(60,")=1,DONE("^PSRX(")=1
 S DONE("^TIU(8925,")=1,DONE("^TIU(8925.1,")=1,DONE("^MAG(2005,")=1,DONE("^MAG(2006.1,")=1
 S DONE("^SD(409.61,")=1,DONE("^SD(403.5,")=1,DONE("^SDEC(409.831,")=1,DONE("^YTT(601.71,")=1
 S DONE("^RMPR(660,")=1,DONE("^DIC(4,")=1,DONE("^DIC(42,")=1,DONE("^DIC(49,")=1
 S DONE("^DIC(31,")=1,DONE("^DG(40.8,")=1,DONE("^DG(391,")=1
 S CNT=0
 O LISTFILE:(READONLY:REWIND)
 N GLIST
 F  U LISTFILE R LINE:1 Q:$ZEOF  D
 . S GROOT=$P(LINE,$C(9),1) Q:GROOT=""
 . Q:$D(DONE(GROOT))
 . S DONE(GROOT)=1
 . S CNT=CNT+1 Q:CNT>180
 . S GLIST(CNT)=GROOT
 C LISTFILE
 U OUTFILE
 N GI S GI=0
 F  S GI=$O(GLIST(GI)) Q:+GI=0  D DUMPONE(GLIST(GI),80)
 C OUTFILE
 U $P
 W "SNAP2_DONE:",OUTFILE," extra_globals=",CNT,!
 Q
 ;
DUMPONE(ROOT,MAXIENS) ; Safely dump up to MAXIENS numeric entries and their scalar subnodes
 N $ETRAP S $ETRAP="S $ECODE="""" Q"
 N GNAME,IEN,ICNT,REF,VAL,SUB,SCNT,SUB2,S2CNT,V2
 S GNAME=$$SHORTNAME(ROOT)
 ; Also capture 0 header node if present
 S REF=ROOT_"0)"
 I $D(@REF)#2 W GNAME,$C(9),"0",$C(9),"0",$C(9),$$CLEAN(@REF),!
 S IEN=0,ICNT=0
 F  S REF=ROOT_"IEN)",IEN=$O(@REF) Q:+IEN=0!(ICNT'<MAXIENS)  D
 . S ICNT=ICNT+1
 . S REF=ROOT_"IEN)"
 . I $D(@REF)#2 W GNAME,$C(9),IEN,$C(9),"_",$C(9),$$CLEAN(@REF),!
 . S SUB="",SCNT=0
 . F  S REF=ROOT_"IEN,SUB)",SUB=$O(@REF) Q:SUB=""!(SCNT>24)  D
 . . S REF=ROOT_"IEN,SUB)"
 . . I $D(@REF)#2 D
 . . . S VAL=@REF
 . . . I VAL'="" S SCNT=SCNT+1 W GNAME,$C(9),IEN,$C(9),SUB,$C(9),$$CLEAN(VAL),!
 . . ; Also grab 1-level numeric sub-entries (e.g. ^ORD(100.98,18,1,1,0))
 . . I $D(@REF)>1 D
 . . . S SUB2=0,S2CNT=0
 . . . F  S REF=ROOT_"IEN,SUB,SUB2)",SUB2=$O(@REF) Q:+SUB2=0!(S2CNT>10)  D
 . . . . S REF=ROOT_"IEN,SUB,SUB2,0)"
 . . . . I $D(@REF)#2 S V2=@REF I V2'="" S S2CNT=S2CNT+1 W GNAME,$C(9),IEN,$C(9),SUB_":"_SUB2,$C(9),$$CLEAN(V2),!
 Q
 ;
SHORTNAME(ROOT) ; Convert ^ORD(100.98, -> ORD10098 and ^DPT( -> DPT
 N R S R=$TR(ROOT,"^(),.","")
 Q R
 ;
CLEAN(X) ;
 Q $TR($G(X),$C(9,10,13),"   ")
