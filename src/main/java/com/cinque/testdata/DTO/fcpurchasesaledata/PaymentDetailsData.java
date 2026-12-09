package com.cinque.testdata.DTO.fcpurchasesaledata;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@Builder
public class PaymentDetailsData {

    private String modeOfPayment;
    private String commission;
    private String discount;
    private String account;
    private String chequeBank;
    private String chequeNumber;
    private String chequeDate;

    private String chequeReceiveBank1;
    private String chequeReceiveNo1;
    private String chequeReceiveDate1;
    private String chequeReceiveAmount1;
    private String chequeReceiveBank2;
    private String chequeReceiveNo2;
    private String chequeReceiveDate2;
    private String chequeReceiveAmount2;
    private String chequeReceiveBank3;
    private String chequeReceiveNo3;
    private String chequeReceiveDate3;
    private String chequeReceiveAmount3;
}
