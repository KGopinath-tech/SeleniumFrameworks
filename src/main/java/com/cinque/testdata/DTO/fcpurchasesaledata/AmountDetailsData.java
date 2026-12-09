package com.cinque.testdata.DTO.fcpurchasesaledata;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@Builder
public class AmountDetailsData {

    private String exchangetype;
    private String currency;
    private String fcamount;
    private String rate;
    private String lcamount;

}
