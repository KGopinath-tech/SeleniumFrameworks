package com.cinque.testdata.mapper.fcpurchasesalemapper;

import com.cinque.testdata.DTO.fcpurchasesaledata.OtherDetailsData;
import com.cinque.testdata.FCPurchaseSaleTestData;

public class OtherDetailsMapper {

    public static OtherDetailsData map (FCPurchaseSaleTestData data){
        return OtherDetailsData.builder()
                .purposeOfExchange(data.getPurposeOfExchange())
                .sourceOfExchange(data.getSourceOfExchange())
                .vesselName(data.getVesselName())
                .UIRNo(data.getUIRNo())
                .CDFNo(data.getCDFNo())
                .remarks(data.getRemarks())
                .suspiciousDesiredState(data.getSuspiciousDesiredState())
                .suspiciousRemarks(data.getSuspiciousRemarks())
                .SARDesiredState(data.getSARDesiredState())
                .SARRemarks(data.getSARRemarks())
                .ISTRDesiredState(data.getISTRDesiredState())
                .ISTRRemarks(data.getISTRRemarks())
                .build();
    }
}
