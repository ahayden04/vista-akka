ZVISTADD ; VistA -> Akka Full ^DD Schema & ^XWB(8994) Parameter Extractor
 ; Exports every FileMan field definition and every RPC signature to /tmp/dd_extract/
 Q
 ;
RUN(OUTDIR) ;
 N U S U="^"
 I $G(OUTDIR)="" S OUTDIR="/tmp/dd_extract"
 D EXTDD(OUTDIR)
 D EXTRPCMETA(OUTDIR)
 W "DD_EXTRACT_DONE:",OUTDIR,!
 Q
 ;
CLEAN(X) ;
 Q $TR($G(X),$C(9,10,13),"   ")
 ;
EXTDD(DIR) ; Export all ^DD field definitions for every top-level ^DIC file
 N F,FNUM,FLD,F0,FNAME,SPEC,P3,LOC,NODE,PC,SUB,ISWP
 S F=DIR_"/dd_fields.tsv"
 O F:(NEWVERSION:STREAM:NOWRAP)
 U F W "file_num",$C(9),"field_num",$C(9),"field_name",$C(9),"type_spec",$C(9),"ptr_or_codes",$C(9),"node",$C(9),"piece",$C(9),"subfile",$C(9),"is_wp",!
 S FNUM=0 F  S FNUM=$O(^DIC(FNUM)) Q:+FNUM=0  D
 . Q:$P($G(^DIC(FNUM,0)),U,1)=""
 . S FLD=0 F  S FLD=$O(^DD(FNUM,FLD)) Q:+FLD=0  D
 . . S F0=$G(^DD(FNUM,FLD,0)) Q:F0=""
 . . S FNAME=$$CLEAN($P(F0,U,1))
 . . S SPEC=$$CLEAN($P(F0,U,2))
 . . S P3=$$CLEAN($P(F0,U,3))
 . . S LOC=$P(F0,U,4)
 . . S NODE=$$CLEAN($P(LOC,";",1))
 . . S PC=$$CLEAN($P(LOC,";",2))
 . . S SUB="",ISWP=0
 . . I +SPEC>0 D
 . . . S SUB=+SPEC
 . . . I $P($G(^DD(SUB,.01,0)),U,2)["W" S ISWP=1
 . . U F W FNUM,$C(9),FLD,$C(9),FNAME,$C(9),SPEC,$C(9),P3,$C(9),NODE,$C(9),PC,$C(9),SUB,$C(9),ISWP,!
 C F
 U $P
 Q
 ;
EXTRPCMETA(DIR) ; Export ^XWB(8994) full metadata & parameter list
 N F,IEN,N0,NAME,TAG,RTN,RTYP,AVAIL,WRAP,PI,P0,PNAME,PTYPE,PREQ,PSEQ,PLIST,DESC,DI,DL
 S F=DIR_"/rpc_meta.tsv"
 O F:(NEWVERSION:STREAM:NOWRAP)
 U F W "ien",$C(9),"name",$C(9),"tag",$C(9),"routine",$C(9),"return_type",$C(9),"availability",$C(9),"params",$C(9),"desc",!
 S IEN=0 F  S IEN=$O(^XWB(8994,IEN)) Q:+IEN=0  D
 . S N0=$G(^XWB(8994,IEN,0)) Q:N0=""
 . S NAME=$$CLEAN($P(N0,U,1))
 . S TAG=$$CLEAN($P(N0,U,2))
 . S RTN=$$CLEAN($P(N0,U,3))
 . S RTYP=$$CLEAN($P(N0,U,4))
 . S AVAIL=$$CLEAN($P(N0,U,5))
 . S PLIST="",PI=0
 . F  S PI=$O(^XWB(8994,IEN,2,PI)) Q:+PI=0  D
 . . S P0=$G(^XWB(8994,IEN,2,PI,0)) Q:P0=""
 . . S PNAME=$$CLEAN($P(P0,U,1)),PTYPE=$P(P0,U,2),PREQ=$P(P0,U,4),PSEQ=$P(P0,U,5)
 . . N ITEM S ITEM=PNAME_":"_PTYPE_":"_PREQ_":"_PSEQ
 . . S PLIST=$S(PLIST="":ITEM,1:PLIST_"|"_ITEM)
 . S DESC="",DI=0
 . F  S DI=$O(^XWB(8994,IEN,1,DI)) Q:+DI=0!(DI>3)  D
 . . S DL=$$CLEAN($G(^XWB(8994,IEN,1,DI,0)))
 . . I DL'="" S DESC=$S(DESC="":DL,1:DESC_" "_DL)
 . U F W IEN,$C(9),NAME,$C(9),TAG,$C(9),RTN,$C(9),RTYP,$C(9),AVAIL,$C(9),PLIST,$C(9),DESC,!
 C F
 U $P
 Q
