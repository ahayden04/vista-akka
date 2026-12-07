ZVISTASNAP ; Export compact live FileMan global snapshot from va-east for Akka Java RPC execution
 ; Writes key ^DPT, ^VA(200), ^DIC(4/42/49), ^SC, ^GMR, ^PSRX, ^OR, ^ORD, ^TIU, ^XTV nodes to TSV
 Q
 ;
RUN(OUTFILE) ;
 N U S U="^"
 I $G(OUTFILE)="" S OUTFILE="/tmp/dd_extract/va_east_globals.tsv"
 O OUTFILE:(NEWVERSION:STREAM:NOWRAP)
 U OUTFILE
 W "global",$C(9),"ien",$C(9),"node",$C(9),"val",!
 ; Core clinical & VistA reference globals (bounded cleanly)
 D DUMP("^DPT(","DPT",50)
 D DUMP("^VA(200,","VA200",40)
 D DUMP("^DIC(4,","DIC4",30)
 D DUMP("^DIC(42,","DIC42",30)
 D DUMP("^DIC(49,","DIC49",40)
 D DUMP("^SC(","SC",60)
 D DUMP("^GMR(120.8,","GMR1208",50)
 D DUMP("^GMR(120.5,","GMR1205",60)
 D DUMP("^PSRX(","PSRX",50)
 D DUMP("^OR(100,","OR100",60)
 D DUMP("^ORD(101.43,","ORD10143",60)
 D DUMP("^ORD(100.98,","ORD10098",50)
 D DUMP("^TIU(8925,","TIU8925",50)
 D DUMP("^TIU(8925.1,","TIU89251",60)
 D DUMP("^MAG(2005,","MAG2005",30)
 D DUMP("^MAG(2006.1,","MAG20061",20)
 D DUMP("^YTT(601.71,","YTT60171",40)
 D DUMP("^RMPR(660,","RMPR660",30)
 D DUMP("^SD(409.61,","SD40961",30)
 D DUMP("^XTV(8989.51,","XTV898951",40)
 C OUTFILE
 U $P
 W "SNAP_DONE:",OUTFILE,!
 Q
 ;
DUMP(ROOT,GNAME,MAXIENS) ;
 N IEN,CNT,NODE,REF,VAL
 S IEN=0,CNT=0
 F  S REF=ROOT_IEN_")",IEN=$O(@REF) Q:+IEN=0!(CNT'<MAXIENS)  D
 . S CNT=CNT+1
 . ; Always dump 0 node plus common scalar subnodes
 . N N0 S REF=ROOT_IEN_",0)",N0=$G(@REF)
 . I N0'="" W GNAME,$C(9),IEN,$C(9),"0",$C(9),$$CLEAN(N0),!
 . F NODE=".11",".13",".3",".32",".36","1","2","3","MPI","VET" D
 . . S REF=ROOT_IEN_","""_NODE_""")",VAL=$G(@REF)
 . . I VAL'="" W GNAME,$C(9),IEN,$C(9),NODE,$C(9),$$CLEAN(VAL),!
 Q
 ;
CLEAN(X) ;
 Q $TR($G(X),$C(9,10,13),"   ")
