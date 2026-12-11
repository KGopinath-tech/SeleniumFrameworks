package com.cinque.pages.commonfcpurchasesale;


import com.cinque.testdata.DTO.fcpurchasesaledata.OtherDetailsData;
import org.openqa.selenium.By;
import static com.cinque.utils.SeleniumUtils.*;
import static com.cinque.enums.WaitType.*;

public class OtherDetails {

    private static final By DRP_PURPOSE = By.id("PurposeOfExchange");
    private static final By DRP_SOURCE_OF_INCOME = By.id("SourceOfIncome");
    private static final By TXT_VESSEL_NAME = By.id("VesselName");
    private static final By TXT_UIR_NO = By.xpath("//input[@id='UIRRef']");
    private static final By TXT_CDF_REFERENCE_NO = By.xpath("//input[@id='CDFREFNO']");
    private static final By TXT_REMARKS = By.xpath("//input[@id='Remarks']");
    private static final By DGE_SUSPICIOUS = By.xpath("//label[normalize-space()='Suspicious']/preceding-sibling::*[@id='flexCheckDefault']");
    private static final By TXT_SUSPICIOUS_REMARKS = By.id("SuspiciousRemarks");
    private static final By DGE_SAR = By.xpath("//label[normalize-space()='SAR']/preceding-sibling::*[@id='flexCheckDefault']");
    private static final By TXT_SAR_REMARKS = By.id("SARRemarks");
    private static final By DGE_ISTR = By.xpath("//label[normalize-space()='ISTR']/preceding-sibling::*[@id='flexCheckDefault']");
    private static final By TXT_ISTR_REMARKS = By.id("ISTRRemarks");

    private void selectPurposeOfExchange(String purpose) { selectDropdownWithRetry(DRP_PURPOSE, purpose);}
    private void selectSourceOfIncome(String income){ selectDropdownWithRetry(DRP_SOURCE_OF_INCOME, income);}
    private void enterVesselName(String vesselName){ sendKeys(TXT_VESSEL_NAME, vesselName, CLICKABLE, "Vessel Name" );}
    private void enterUIRNo(String No){ sendKeys(TXT_UIR_NO, No, CLICKABLE, "UIR No" );}
    private void enterCDFReferenceNo(String No){ sendKeys(TXT_CDF_REFERENCE_NO,  No, CLICKABLE, "CDF Reference No" );}
    private void enterRemarks(String remarks){ sendKeys(TXT_REMARKS, remarks, CLICKABLE, "Remarks" );}
    private void enableSuspiciousButton(boolean desireState){ setToggle(DGE_SUSPICIOUS, desireState); }
    private void enterSuspiciousRemarks(String remarks){ sendKeys(TXT_SUSPICIOUS_REMARKS,  remarks, CLICKABLE, "Suspicious Remarks" );}
    private void enableSARButton(boolean desireState){ setToggle(DGE_SAR, desireState); }
    private void enterSARRemarks(String remarks){ sendKeys(TXT_SAR_REMARKS,   remarks, CLICKABLE, "SAR Remarks" );}
    private void enableISTRButton(boolean desireState){ setToggle(DGE_ISTR, desireState); }
    private void enterISTRRemarks(String remarks){ sendKeys(TXT_ISTR_REMARKS,   remarks, CLICKABLE, "ISTR Remarks" );}

    public void fillOtherDetails(OtherDetailsData data){
        selectPurposeOfExchange(data.getPurposeOfExchange());
        selectSourceOfIncome(data.getSourceOfExchange());
        if(isNotBlank(data.getVesselName())){
            enterVesselName(data.getVesselName());
        }
        if(isNotBlank(data.getUIRNo())){
            enterUIRNo(data.getUIRNo());
        }
        if(isNotBlank(data.getCDFNo())){
            enterCDFReferenceNo(data.getCDFNo());
        }
        if (isNotBlank(data.getRemarks())){
            enterRemarks(data.getRemarks());
        }
        if(isNotBlank(data.getSuspiciousDesiredState())) {
            enableSuspiciousButton(Boolean.parseBoolean(data.getSuspiciousDesiredState()));
        }
        if((data.getSuspiciousDesiredState().equalsIgnoreCase("True"))) {
            enterSuspiciousRemarks(data.getSuspiciousRemarks());
        }
        if (isNotBlank(data.getSARDesiredState())){
            enableSARButton(Boolean.parseBoolean(data.getSARDesiredState()));
        }
        if((data.getSARDesiredState().equalsIgnoreCase("True"))) {
            enterSARRemarks(data.getSARRemarks());
        }
        if(isNotBlank(data.getISTRDesiredState())) {
            enableISTRButton(Boolean.parseBoolean(data.getISTRDesiredState()));
        }
        if((data.getISTRDesiredState().equalsIgnoreCase("True"))) {
            enterISTRRemarks(data.getISTRRemarks());
        }
    }
}
