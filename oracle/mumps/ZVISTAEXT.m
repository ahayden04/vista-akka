ZVISTAEXT ; VistA -> Akka Complete FileMan & RPC Catalog Extractor
 ; Dumps ^DIC(9.4), ^DIC/^DD files & pointers, and ^XWB(8994) RPCs to /tmp/extract/*.tsv
 Q
 ;
RUN(OUTDIR) ;
 N U S U="^"
 I $G(OUTDIR)="" S OUTDIR="/tmp/extract"
 D EXTPKGS(OUTDIR)
 D EXTFILES(OUTDIR)
 D EXTPTRS(OUTDIR)
 D EXTRPCS(OUTDIR)
 W "EXTRACT_DONE:",OUTDIR,!
 Q
 ;
CLEAN(X) ; Strip tabs/CR/LF for safe TSV
 N R S R=$TR($G(X),$C(9,10,13),"   ")
 Q R
 ;
EXTPKGS(DIR) ; Export ^DIC(9.4) packages + owned files + additional prefixes
 N F1,F2,IEN,N0,NAME,PFX,DESC,VER,ADD,AI,FI,FNUM
 S F1=DIR_"/packages.tsv",F2=DIR_"/pkg_files.tsv"
 O F1:(NEWVERSION:STREAM:NOWRAP)
 O F2:(NEWVERSION:STREAM:NOWRAP)
 U F1 W "ien",$C(9),"name",$C(9),"prefix",$C(9),"short_desc",$C(9),"version",$C(9),"addl_prefixes",!
 U F2 W "pkg_ien",$C(9),"file_num",!
 S IEN=0 F  S IEN=$O(^DIC(9.4,IEN)) Q:+IEN=0  D
 . S N0=$G(^DIC(9.4,IEN,0)) Q:N0=""
 . S NAME=$$CLEAN($P(N0,U,1))
 . S PFX=$$CLEAN($P(N0,U,2))
 . S DESC=$$CLEAN($P(N0,U,3))
 . S VER=$$CLEAN($G(^DIC(9.4,IEN,"VERSION")))
 . S ADD="",AI=0
 . F  S AI=$O(^DIC(9.4,IEN,14,AI)) Q:+AI=0  D
 . . N AP S AP=$$CLEAN($P($G(^DIC(9.4,IEN,14,AI,0)),U,1))
 . . I AP'="" S ADD=$S(ADD="":AP,1:ADD_","_AP)
 . U F1 W IEN,$C(9),NAME,$C(9),PFX,$C(9),DESC,$C(9),VER,$C(9),ADD,!
 . S FI=0 F  S FI=$O(^DIC(9.4,IEN,4,FI)) Q:+FI=0  D
 . . S FNUM=+$P($G(^DIC(9.4,IEN,4,FI,0)),U,1)
 . . I FNUM>0 U F2 W IEN,$C(9),FNUM,!
 C F1 C F2
 U $P
 Q
 ;
EXTFILES(DIR) ; Export ^DIC files, global roots, field counts, record counts
 N F,FNUM,NAME,GLB,FC,FLD,RC,H0
 S F=DIR_"/files.tsv"
 O F:(NEWVERSION:STREAM:NOWRAP)
 U F W "file_num",$C(9),"name",$C(9),"global",$C(9),"field_count",$C(9),"record_count",!
 S FNUM=0 F  S FNUM=$O(^DIC(FNUM)) Q:+FNUM=0  D
 . S NAME=$$CLEAN($P($G(^DIC(FNUM,0)),U,1)) Q:NAME=""
 . S GLB=$$CLEAN($G(^DIC(FNUM,0,"GL")))
 . S FC=0,FLD=0 F  S FLD=$O(^DD(FNUM,FLD)) Q:+FLD=0  S FC=FC+1
 . S RC=0
 . I GLB'="" D
 . . N REF S REF=GLB_"0)"
 . . I $D(@REF) S RC=+$P($G(@REF),U,4)
 . U F W FNUM,$C(9),NAME,$C(9),GLB,$C(9),FC,$C(9),RC,!
 C F
 U $P
 Q
 ;
EXTPTRS(DIR) ; Export FileMan ^DD pointer and variable-pointer edges between files
 N F,FNUM,FLD,F0,SPEC,FNAME,TGT,VI,VTGT
 S F=DIR_"/dd_pointers.tsv"
 O F:(NEWVERSION:STREAM:NOWRAP)
 U F W "src_file",$C(9),"field_num",$C(9),"field_name",$C(9),"dst_file",$C(9),"ptr_type",!
 S FNUM=0 F  S FNUM=$O(^DD(FNUM)) Q:+FNUM=0  D
 . ; Resolve root top-level file if FNUM is a subfile
 . N TOP S TOP=FNUM
 . F  Q:'$D(^DD(TOP,0,"UP"))  S TOP=+$G(^DD(TOP,0,"UP")) Q:TOP=0
 . Q:TOP=0
 . S FLD=0 F  S FLD=$O(^DD(FNUM,FLD)) Q:+FLD=0  D
 . . S F0=$G(^DD(FNUM,FLD,0)) Q:F0=""
 . . S FNAME=$$CLEAN($P(F0,U,1)),SPEC=$P(F0,U,2)
 . . I SPEC["P" D
 . . . S TGT=+$P(SPEC,"P",2)
 . . . I TGT>0,TGT'=TOP U F W TOP,$C(9),FLD,$C(9),FNAME,$C(9),TGT,$C(9),"P",!
 . . I SPEC["V" D
 . . . S VI=0 F  S VI=$O(^DD(FNUM,FLD,"V",VI)) Q:+VI=0  D
 . . . . S VTGT=+$P($G(^DD(FNUM,FLD,"V",VI,0)),U,1)
 . . . . I VTGT>0,VTGT'=TOP U F W TOP,$C(9),FLD,$C(9),FNAME,$C(9),VTGT,$C(9),"V",!
 C F
 U $P
 Q
 ;
EXTRPCS(DIR) ; Export ^XWB(8994) Remote Procedure Call catalog
 N F,IEN,N0,NAME,TAG,RTN,RTYP,AVAIL,DESC
 S F=DIR_"/rpcs.tsv"
 O F:(NEWVERSION:STREAM:NOWRAP)
 U F W "ien",$C(9),"name",$C(9),"tag",$C(9),"routine",$C(9),"return_type",$C(9),"availability",$C(9),"desc",!
 S IEN=0 F  S IEN=$O(^XWB(8994,IEN)) Q:+IEN=0  D
 . S N0=$G(^XWB(8994,IEN,0)) Q:N0=""
 . S NAME=$$CLEAN($P(N0,U,1))
 . S TAG=$$CLEAN($P(N0,U,2))
 . S RTN=$$CLEAN($P(N0,U,3))
 . S RTYP=$$CLEAN($P(N0,U,4))
 . S AVAIL=$$CLEAN($P(N0,U,5))
 . S DESC=$$CLEAN($G(^XWB(8994,IEN,1,1,0)))
 . U F W IEN,$C(9),NAME,$C(9),TAG,$C(9),RTN,$C(9),RTYP,$C(9),AVAIL,$C(9),DESC,!
 C F
 U $P
 Q
