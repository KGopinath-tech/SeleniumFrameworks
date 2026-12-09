package com.cinque.testdata;

import io.github.sskorol.data.Column;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class FCPurchaseSaleTestData {

    @Column(name ="testcasename")
    private String testcasename;
    @Column(name="username")
    private String username;
    @Column(name="password")
    private String password;
    @Column(name= "toastType")
    private String toastType;
    @Column(name ="expectedMessages")
    private String expectedMessage;

    //Customer Details section
    @Column(name="customertype")
    private String customertype;
    @Column(name="firstname")
    private String firstname;
    @Column(name="middlename")
    private String middlename;
    @Column(name="lastname")
    private String lastname;
    @Column(name="riskcategory")
    private String riskcategory;
    @Column(name="gender")
    private String gender;
    @Column(name="residenttype")
    private String residenttype;
    @Column(name="nationality")
    private String nationality;
    @Column(name="dob")
    private String dob;
    @Column(name="countryofbirth")
    private String countryofbirth;
    @Column(name="mobilenumber")
    private String mobilenumber;
    @Column(name="idtype")
    private String idtype;
    @Column(name="idnumber")
    private String idnumber;
    @Column(name="idissuedate")
    private String idissuedate;
    @Column(name="idexpirydate")
    private String idexpirydate;
    @Column(name="countryofissue")
    private String countryofissue;
    @Column(name="placeofissue")
    private String placeofissue;
    @Column(name="address")
    private String address;
    @Column(name="email")
    private String email;
    @Column(name="homecountryaddress")
    private String homecountryaddress;
    @Column(name="visanumber")
    private String visanumber;
    @Column(name="visaexpirydate")
    private String visaexpirydate;
    @Column(name="economicactivity")
    private String economicactivity;
    @Column(name="employer")
    private String employer;
    @Column(name="occupation")
    private String occupation;

    @Column(name="remitterid")
    private String remitterid;
    @Column(name="representativename")
    private String representativename;

    //Amount Details Section
    @Column(name="exchangetype")
    private String exchangetype;
    @Column(name="currency")
    private String currency;
    @Column(name="fcamount")
    private String fcamount;
    @Column(name="rate")
    private String rate;
    @Column(name="lcamount")
    private String lcamount;

    //Payment Details Section
    @Column(name="modeOfPayment")
    private String modeOfPayment;
    @Column(name="commission")
    private String commission;
    @Column(name="discount")
    private String discount;
    @Column(name="account")
    private String account;
    @Column(name="chequeBank")
    private String chequeBank;
    @Column(name="chequeNumber")
    private String chequeNumber;
    @Column(name="chequeDate")
    private String chequeDate;

    @Column(name="chequeReceiveBank1")
    private String chequeReceiveBank1;
    @Column(name="chequeReceiveNo1")
    private String chequeReceiveNo1;
    @Column(name="chequeReceiveDate1")
    private String chequeReceiveDate1;
    @Column(name="chequeReceiveAmount1")
    private String chequeReceiveAmount1;
    @Column(name="chequeReceiveBank2")
    private String chequeReceiveBank2;
    @Column(name="chequeReceiveNo2")
    private String chequeReceiveNo2;
    @Column(name="chequeReceiveDate2")
    private String chequeReceiveDate2;
    @Column(name="chequeReceiveAmount2")
    private String chequeReceiveAmount2;
    @Column(name="chequeReceiveBank3")
    private String chequeReceiveBank3;
    @Column(name="chequeReceiveNo3")
    private String chequeReceiveNo3;
    @Column(name="chequeReceiveDate3")
    private String chequeReceiveDate3;
    @Column(name="chequeReceiveAmount3")
    private String chequeReceiveAmount3;

    //Other Details Section
    @Column(name="purposeOfExchange")
    private String purposeOfExchange;
    @Column(name="sourceOfExchange")
    private String sourceOfExchange;
    @Column(name="vesselName")
    private String vesselName;
    @Column(name="UIRNo")
    private String UIRNo;
    @Column(name="CDFNo")
    private String CDFNo;
    @Column(name="remarks")
    private String remarks;
    @Column(name="suspiciousDesiredState")
    private String suspiciousDesiredState;
    @Column(name="suspiciousRemarks")
    private String suspiciousRemarks;
    @Column(name="SARDesiredState")
    private String SARDesiredState;
    @Column(name="SARRemarks")
    private String SARRemarks;
    @Column(name="ISTRDesiredState")
    private String ISTRDesiredState;
    @Column(name="ISTRRemarks")
    private String ISTRRemarks;
}
