ZVISTARPC ; VistA -> Akka Live Read-Only RPC Ground-Truth Oracle Harness
 ; Safely invokes READ_QUERY ^XWB(8994) RPCs inside va-east under $ETRAP and writes canonical outputs
 Q
 ;
RUNONE(TAG,RTN,RTYP,ARGC,A1,A2,A3,OUTFILE) ; Execute a single RPC safely in an isolated MUMPS process
 N U,DT,DTIME,DUZ,IO,IOF,IOM,IOSL,XWBY,OUT,I,N,CNT
 S U="^",DT=3261204,DTIME=300,IO="/dev/null",IOF="#",IOM=80,IOSL=24
 S DUZ=1,DUZ(0)="@",DUZ(2)=500
 S $ETRAP="G ERR^ZVISTARPC"
 I RTYP=4 S XWBY=$NA(^TMP("ZVISTARPC",$J)) K @XWBY
 E  K XWBY
 I ARGC=0 D @(TAG_"^"_RTN_"(.XWBY)")
 I ARGC=1 D @(TAG_"^"_RTN_"(.XWBY,A1)")
 I ARGC=2 D @(TAG_"^"_RTN_"(.XWBY,A1,A2)")
 I ARGC=3 D @(TAG_"^"_RTN_"(.XWBY,A1,A2,A3)")
 O OUTFILE:(NEWVERSION:STREAM:NOWRAP)
 U OUTFILE
 W "STATUS",":","OK",!
 I RTYP=4 D
 . S I="",CNT=0
 . F  S I=$O(@XWBY@(I)) Q:I=""!(CNT>49)  D
 . . S CNT=CNT+1
 . . W "LINE:",$$CLEAN($G(@XWBY@(I))),!
 . K @XWBY
 E  I $D(XWBY)=1 D
 . W "LINE:",$$CLEAN($G(XWBY)),!
 E  I $D(XWBY)>1 D
 . S I="",CNT=0
 . F  S I=$O(XWBY(I)) Q:I=""!(CNT>49)  D
 . . S CNT=CNT+1
 . . W "LINE:",$$CLEAN($G(XWBY(I))),!
 C OUTFILE
 U $P
 Q
 ;
ERR ; Error trap: record exact YottaDB $ZSTATUS cleanly without crashing batch
 N Z S Z=$ZSTATUS
 S $ECODE=""
 O OUTFILE:(NEWVERSION:STREAM:NOWRAP)
 U OUTFILE
 W "STATUS",":","YDB_ERR",!
 W "ERR:",$$CLEAN(Z),!
 C OUTFILE
 U $P
 HALT
 ;
CLEAN(X) ;
 Q $TR($G(X),$C(10,13),"  ")
