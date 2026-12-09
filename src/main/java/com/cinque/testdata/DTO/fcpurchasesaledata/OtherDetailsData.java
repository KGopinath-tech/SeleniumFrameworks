package com.cinque.testdata.DTO.fcpurchasesaledata;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@Builder
public class OtherDetailsData {

    private String purposeOfExchange;
    private String sourceOfExchange;
    private String vesselName;
    private String UIRNo;
    private String CDFNo;
    private String remarks;
    private String suspiciousDesiredState;
    private String suspiciousRemarks;
    private String SARDesiredState;
    private String SARRemarks;
    private String ISTRDesiredState;
    private String ISTRRemarks;

}
