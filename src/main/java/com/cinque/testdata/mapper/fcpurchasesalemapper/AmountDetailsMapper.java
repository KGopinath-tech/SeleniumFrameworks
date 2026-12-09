package com.cinque.testdata.mapper.fcpurchasesalemapper;

import com.cinque.testdata.DTO.fcpurchasesaledata.AmountDetailsData;
import com.cinque.testdata.FCPurchaseSaleTestData;

public class AmountDetailsMapper {

    public static AmountDetailsData map (FCPurchaseSaleTestData data){
        return AmountDetailsData.builder()
                .exchangetype(data.getExchangetype())
                .currency(data.getCurrency())
                .fcamount(data.getFcamount())
                .rate(data.getRate())
                .lcamount(data.getLcamount())
                .build();
    }
}
