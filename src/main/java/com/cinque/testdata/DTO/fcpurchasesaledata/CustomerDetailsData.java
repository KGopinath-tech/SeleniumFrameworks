package com.cinque.testdata.DTO.fcpurchasesaledata;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@Builder
public class CustomerDetailsData {

    private String customertype;
    private String firstname;
    private String middlename;
    private String lastname;
    private String riskcategory;
    private String gender;
    private String residenttype;
    private String nationality;
    private String dob;
    private String countryofbirth;
    private String mobilenumber;
    private String idtype;
    private String idnumber;
    private String idissuedate;
    private String idexpirydate;
    private String countryofissue;
    private String placeofissue;
    private String address;
    private String email;
    private String homecountryaddress;
    private String visanumber;
    private String visaexpirydate;
    private String economicactivity;
    private String employer;
    private String occupation;

    private String remitterid;
    private String representativename;

}
