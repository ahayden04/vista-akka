ZVISTASEED ; Deterministic VistA Sanitizer, Site Configurator & Synthetic Clinical Seeder
 ; Purges pre-baked VEHU training patients cleanly while preserving all reference
 ; dictionaries, configures unique hospital identity, and seeds synthetic cohorts.
 Q
 ;
PURGE ; Cleanly reset clinical patient globals while keeping FileMan headers & dictionaries
 N H,U S U="^"
 ; Patients ^DPT (File #2)
 S H=$P($G(^DPT(0)),U,1,2) K ^DPT S ^DPT(0)=$S(H'="":H,1:"PATIENT^2I")_"^0^0"
 ; Allergies ^GMR(120.8) & Assessments ^GMR(120.86)
 S H=$P($G(^GMR(120.8,0)),U,1,2) K ^GMR(120.8) S ^GMR(120.8,0)=$S(H'="":H,1:"PATIENT ALLERGIES^120.8I")_"^0^0"
 S H=$P($G(^GMR(120.86,0)),U,1,2) K ^GMR(120.86) S ^GMR(120.86,0)=$S(H'="":H,1:"ADVERSE REACTION ASSESSMENT^120.86P")_"^0^0"
 ; Vitals ^GMR(120.5)
 S H=$P($G(^GMR(120.5,0)),U,1,2) K ^GMR(120.5) S ^GMR(120.5,0)=$S(H'="":H,1:"GMRV VITAL MEASUREMENT^120.5ID")_"^0^0"
 ; Orders ^OR(100)
 S H=$P($G(^OR(100,0)),U,1,2) K ^OR(100) S ^OR(100,0)=$S(H'="":H,1:"ORDER^100")_"^0^0"
 ; TIU Clinical Notes ^TIU(8925)
 S H=$P($G(^TIU(8925,0)),U,1,2) K ^TIU(8925) S ^TIU(8925,0)=$S(H'="":H,1:"TIU DOCUMENT^8925I")_"^0^0"
 ; Outpatient Pharmacy Prescriptions ^PSRX & Pharmacy Patient ^PS(55)
 S H=$P($G(^PSRX(0)),U,1,2) K ^PSRX S ^PSRX(0)=$S(H'="":H,1:"PRESCRIPTION^52I")_"^0^0"
 S H=$P($G(^PS(55,0)),U,1,2) K ^PS(55) S ^PS(55,0)=$S(H'="":H,1:"PHARMACY PATIENT^55P")_"^0^0"
 ; Lab Data ^LR
 S H=$P($G(^LR(0)),U,1,2) K ^LR S ^LR(0)=$S(H'="":H,1:"LAB DATA^63")_"^0^0"
 ; Clinical Reminders Index
 K ^PXRMINDX
 W "PURGE_OK",!
 Q
 ;
SETSITE(STATION,SITENAME) ; Stamp hospital Station Number & Institution Name
 N U,INST S U="^"
 S INST=+$P($G(^XTV(8989.3,1,"XUS")),U,17)
 I INST=0 S INST=500
 S $P(^DIC(4,INST,0),U,1)=SITENAME
 S ^DIC(4,INST,99)=STATION
 S ^DIC(4,"D",STATION,INST)=""
 S ^DIC(4,"B",SITENAME,INST)=""
 S $P(^XTV(8989.3,1,"XUS"),U,17)=INST
 W "SITE_SET:",STATION,"|",SITENAME,"|INST=",INST,!
 Q
 ;
SEEDFILE(PATH) ; Load deterministic TSV seed records: TYPE|fields...
 N U,LINE,TYPE,EOF S U="^"
 O PATH:(READONLY)
 S EOF=0
 F  U PATH R LINE Q:$ZEOF  D
 . Q:LINE=""
 . Q:$E(LINE,1)="#"
 . S TYPE=$P(LINE,$C(9),1)
 . I TYPE="PATIENT" D ADDPAT(LINE)
 . I TYPE="ALLERGY" D ADDALG(LINE)
 . I TYPE="VITAL" D ADDVIT(LINE)
 . I TYPE="MED" D ADDMED(LINE)
 . I TYPE="LAB" D ADDLAB(LINE)
 . I TYPE="ORDER" D ADDORD(LINE)
 . I TYPE="NOTE" D ADDNOT(LINE)
 C PATH
 U $P
 W "SEED_COMPLETE:",PATH,!
 Q
 ;
ADDPAT(L) ; PATIENT\tDFN\tNAME\tSEX\tDOB_FM\tSSN\tICN\tCITY\tSTATE
 N DFN,NAME,SEX,DOB,SSN,ICN,CITY,STATE,BS5
 S DFN=+$P(L,$C(9),2),NAME=$P(L,$C(9),3),SEX=$P(L,$C(9),4)
 S DOB=$P(L,$C(9),5),SSN=$P(L,$C(9),6),ICN=$P(L,$C(9),7)
 S CITY=$P(L,$C(9),8),STATE=$P(L,$C(9),9)
 S ^DPT(DFN,0)=NAME_U_SEX_U_DOB_"^^^^^^"_SSN
 S ^DPT(DFN,.11)="100 VETERANS WAY^^^"_CITY_"^"_STATE_"^78701"
 I ICN'="" S ^DPT(DFN,"MPI")=ICN_"^1^1^^" S ^DPT("AICN",ICN,DFN)=""
 S ^DPT(DFN,"LR")=DFN
 S ^LR(DFN,0)=DFN_"^2^"_DFN
 S ^DPT("B",NAME,DFN)=""
 S ^DPT("SSN",SSN,DFN)=""
 S BS5=$E(NAME,1)_$E(SSN,$L(SSN)-3,$L(SSN))
 S ^DPT("BS5",BS5,DFN)=""
 S $P(^DPT(0),U,3)=DFN,$P(^DPT(0),U,4)=$P(^DPT(0),U,4)+1
 S $P(^LR(0),U,3)=DFN,$P(^LR(0),U,4)=$P(^LR(0),U,4)+1
 ; If running as IHS RPMS clinic (Station 600), also populate IHS ^AUPNPAT / ^AUPNVSIT / ^AUPNPROB namespaces
 I $G(^DIC(4,500,99))=600 D
 . S ^AUPNPAT(DFN,0)=DFN_"^600^"_DOB_"^1"
 . S ^AUPNPAT(DFN,41,600,0)="600^IHS"_DFN
 . S ^AUPNVSIT(DFN*10,0)="3261201.0900^600^I^"_DFN_"^PCC"
 . S ^AUPNPROB(DFN*10,0)="E11.9^"_DFN_"^600^A^IHS RPMS PROBLEM LIST"
 Q
 ;
ADDALG(L) ; ALLERGY\tIEN\tDFN\tREACTANT\tTYPE\tSEVERITY\tSYMPTOM\tOBS_DT\tVERIFIED
 N IEN,DFN,REACT,ATYP,SEV,SYMP,ODT,VER
 S IEN=+$P(L,$C(9),2),DFN=+$P(L,$C(9),3),REACT=$P(L,$C(9),4)
 S ATYP=$P(L,$C(9),5),SEV=$P(L,$C(9),6),SYMP=$P(L,$C(9),7)
 S ODT=$P(L,$C(9),8),VER=$P(L,$C(9),9)
 S ^GMR(120.8,IEN,0)=DFN_U_REACT_"^^"_ODT_"^1^h^^^^^^^^^^"_VER_"^"_ODT_"^^^"_ATYP
 S ^GMR(120.8,IEN,10,0)="^120.81P^1^1"
 S ^GMR(120.8,IEN,10,1,0)=SYMP_"^^"_ODT
 S ^GMR(120.8,IEN,"O",0)="^120.85^1^1"
 S ^GMR(120.8,IEN,"O",1,0)=ODT_U_SEV
 S ^GMR(120.8,"B",DFN,IEN)=""
 S ^GMR(120.86,DFN,0)=DFN_"^1^1^"_ODT
 S $P(^GMR(120.8,0),U,3)=IEN,$P(^GMR(120.8,0),U,4)=$P(^GMR(120.8,0),U,4)+1
 Q
 ;
ADDVIT(L) ; VITAL\tIEN\tDFN\tVTYPE\tRATE\tUNITS\tDT_FM
 N IEN,DFN,VT,RATE,UNIT,DTFM
 S IEN=+$P(L,$C(9),2),DFN=+$P(L,$C(9),3),VT=$P(L,$C(9),4)
 S RATE=$P(L,$C(9),5),UNIT=$P(L,$C(9),6),DTFM=$P(L,$C(9),7)
 S ^GMR(120.5,IEN,0)=DTFM_U_DFN_U_VT_U_DTFM_"^1^1^^"_RATE_U_UNIT
 S ^GMR(120.5,"C",DFN,IEN)=""
 S ^GMR(120.5,"AA",DFN,VT,(9999999-DTFM),IEN)=""
 S $P(^GMR(120.5,0),U,3)=IEN,$P(^GMR(120.5,0),U,4)=$P(^GMR(120.5,0),U,4)+1
 Q
 ;
ADDMED(L) ; MED\tIEN\tDFN\tRXNUM\tDRUG\tRXNORM\tDOSE\tSIG\tSTATUS\tISSUE_DT\tQTY\tREFILLS
 N IEN,DFN,RXN,DRUG,RXC,DOSE,SIG,STAT,IDT,QTY,REF
 S IEN=+$P(L,$C(9),2),DFN=+$P(L,$C(9),3),RXN=$P(L,$C(9),4)
 S DRUG=$P(L,$C(9),5),RXC=$P(L,$C(9),6),DOSE=$P(L,$C(9),7)
 S SIG=$P(L,$C(9),8),STAT=$P(L,$C(9),9),IDT=$P(L,$C(9),10)
 S QTY=$P(L,$C(9),11),REF=$P(L,$C(9),12)
 S ^PSRX(IEN,0)=RXN_U_DFN_"^^^1^"_DRUG_U_QTY_"^30^"_REF_"^^^"_IDT_"^"_IDT
 S ^PSRX(IEN,"STA")=STAT
 S ^PSRX(IEN,"SIG")=SIG_"^0"
 S ^PSRX(IEN,"RXNORM")=RXC_U_DOSE
 S ^PSRX("B",RXN,IEN)=""
 S ^PSRX("P",DFN,IEN)=""
 S ^PS(55,DFN,0)=DFN
 S ^PS(55,DFN,"P",IEN,0)=IEN
 S $P(^PSRX(0),U,3)=IEN,$P(^PSRX(0),U,4)=$P(^PSRX(0),U,4)+1
 Q
 ;
ADDLAB(L) ; LAB\tDFN\tIDT\tTEST\tLOINC\tVAL\tUNITS\tFLAG\tREFRANGE
 N DFN,IDT,TEST,LOINC,VAL,UNIT,FLAG,REF,SEQ
 S DFN=+$P(L,$C(9),2),IDT=$P(L,$C(9),3),TEST=$P(L,$C(9),4)
 S LOINC=$P(L,$C(9),5),VAL=$P(L,$C(9),6),UNIT=$P(L,$C(9),7)
 S FLAG=$P(L,$C(9),8),REF=$P(L,$C(9),9)
 S SEQ=$O(^LR(DFN,"CH",IDT,""),-1)+1 S:SEQ<2 SEQ=2
 S ^LR(DFN,"CH",IDT,0)=(9999999-IDT)_"^^"_(9999999-IDT)_"^1^SERUM"
 S ^LR(DFN,"CH",IDT,SEQ)=VAL_U_FLAG_U_TEST_U_LOINC_U_UNIT_U_REF
 Q
 ;
ADDORD(L) ; ORDER\tIEN\tDFN\tTEXT\tPKG\tSTATUS\tSTART_DT\tPROVIDER
 N IEN,DFN,TXT,PKG,STAT,SDT,PRV
 S IEN=+$P(L,$C(9),2),DFN=+$P(L,$C(9),3),TXT=$P(L,$C(9),4)
 S PKG=$P(L,$C(9),5),STAT=$P(L,$C(9),6),SDT=$P(L,$C(9),7),PRV=$P(L,$C(9),8)
 S ^OR(100,IEN,0)=IEN_U_DFN_";DPT(^^"_PRV_U_SDT_"^^^"_SDT_"^^^^^"_PKG
 S ^OR(100,IEN,3)=SDT_U_STAT
 S ^OR(100,IEN,8,0)="^100.008DA^1^1"
 S ^OR(100,IEN,8,1,0)=SDT_"^NW^"_PRV
 S ^OR(100,IEN,8,1,.1,1,0)=TXT
 S ^OR(100,"C",DFN_";DPT(",IEN)=""
 S $P(^OR(100,0),U,3)=IEN,$P(^OR(100,0),U,4)=$P(^OR(100,0),U,4)+1
 Q
 ;
ADDNOT(L) ; NOTE\tIEN\tDFN\tTITLE\tDT_FM\tAUTHOR\tBODY
 N IEN,DFN,TTL,DTFM,AUTH,BODY
 S IEN=+$P(L,$C(9),2),DFN=+$P(L,$C(9),3),TTL=$P(L,$C(9),4)
 S DTFM=$P(L,$C(9),5),AUTH=$P(L,$C(9),6),BODY=$P(L,$C(9),7)
 S ^TIU(8925,IEN,0)=TTL_U_DFN_"^^^7^^"_DTFM
 S ^TIU(8925,IEN,12)=DTFM_U_AUTH
 S ^TIU(8925,IEN,"TEXT",0)="^^1^1^"_DTFM
 S ^TIU(8925,IEN,"TEXT",1,0)=BODY
 S ^TIU(8925,"C",DFN,IEN)=""
 S $P(^TIU(8925,0),U,3)=IEN,$P(^TIU(8925,0),U,4)=$P(^TIU(8925,0),U,4)+1
 Q
