package com.cinque.testdata.mapper.fcpurchasesalemapper;

import com.cinque.testdata.DTO.fcpurchasesaledata.PaymentDetailsData;
import com.cinque.testdata.FCPurchaseSaleTestData;

public class PaymentDetailsMapper {

    public static PaymentDetailsData map (FCPurchaseSaleTestData data){
        return PaymentDetailsData.builder()
                .modeOfPayment(data.getModeOfPayment())
                .commission(data.getCommission())
                .discount(data.getDiscount())
                .account(data.getAccount())
                .chequeBank(data.getChequeBank())
                .chequeNumber(data.getChequeNumber())
                .chequeDate(data.getChequeDate())
                .chequeReceiveBank1(data.getChequeReceiveBank1())
                .chequeReceiveNo1(data.getChequeReceiveNo1())
                .chequeReceiveDate1(data.getChequeReceiveDate1())
                .chequeReceiveAmount1(data.getChequeReceiveAmount1())
                .chequeReceiveBank2(data.getChequeReceiveBank2())
                .chequeReceiveNo2(data.getChequeReceiveNo2())
                .chequeReceiveDate2(data.getChequeReceiveDate2())
                .chequeReceiveAmount2(data.getChequeReceiveAmount2())
                .chequeReceiveBank3(data.getChequeReceiveBank3())
                .chequeReceiveNo3(data.getChequeReceiveNo3())
                .chequeReceiveDate3(data.getChequeReceiveDate3())
                .chequeReceiveAmount3(data.getChequeReceiveAmount3())
                .build();
    }
}
