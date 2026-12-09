package com.cinque.testdata.mapper.fcpurchasesalemapper;

import com.cinque.testdata.DTO.fcpurchasesaledata.CustomerDetailsData;
import com.cinque.testdata.FCPurchaseSaleTestData;

public class CustomerDetailsMapper {

    public static CustomerDetailsData map (FCPurchaseSaleTestData data){
        return CustomerDetailsData.builder()
                .customertype(data.getCustomertype())
                .firstname(data.getFirstname())
                .middlename(data.getMiddlename())
                .lastname(data.getLastname())
                .riskcategory(data.getRiskcategory())
                .gender(data.getGender())
                .residenttype(data.getResidenttype())
                .nationality(data.getNationality())
                .dob(data.getDob())
                .countryofbirth(data.getCountryofbirth())
                .mobilenumber(data.getMobilenumber())
                .idtype(data.getIdtype())
                .idnumber(data.getIdnumber())
                .idissuedate(data.getIdissuedate())
                .idexpirydate(data.getIdexpirydate())
                .countryofissue(data.getCountryofissue())
                .placeofissue(data.getPlaceofissue())
                .address(data.getAddress())
                .email(data.getEmail())
                .homecountryaddress(data.getHomecountryaddress())
                .visanumber(data.getVisanumber())
                .visaexpirydate(data.getVisaexpirydate())
                .economicactivity(data.getEconomicactivity())
                .employer(data.getEmployer())
                .occupation(data.getOccupation())
                .remitterid(data.getRemitterid())
                .representativename(data.getRepresentativename()).build();
    }
}
