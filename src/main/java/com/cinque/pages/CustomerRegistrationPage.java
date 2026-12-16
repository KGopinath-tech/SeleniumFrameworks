package com.cinque.pages;

import com.cinque.pages.commonregistration.*;
import com.cinque.testdata.DTO.customerregisterdata.*;
import org.openqa.selenium.By;
import java.util.List;
import static com.cinque.enums.WaitType.*;
import static com.cinque.utils.MessageUtils.waitForNgxSpinner;
import static com.cinque.utils.SeleniumUtils.*;

public class CustomerRegistrationPage {


    private final PersonalDetailsComponents personalDetails = new PersonalDetailsComponents();
    private final AddressComponents address = new AddressComponents();
    private final EmploymentComponents employmentDetails = new EmploymentComponents();
    private final FinancialDetailsComponents financialDetails = new FinancialDetailsComponents();
    private final OtherDetailsComponents otherDetails = new OtherDetailsComponents();
    private final PromotionComponents promotionDetails = new PromotionComponents();
    private final IdentityDetailsComponents identityDetails = new IdentityDetailsComponents();
    private final RepresentativeDetailsComponents representativeDetails = new RepresentativeDetailsComponents();

    public void fillIndividualPersonalDetails(PersonalDetailsData data){personalDetails.fillIndividualPersonalDetails(data);}
    public void fillCorporatePersonalDetails(PersonalDetailsData data){personalDetails.fillCorporatePersonalDetails(data);}
    public void fillAddressDetails(AddressDetailsData data){address.fillAddress(data);}
    public void fillEmploymentDetails(String employerName, String occupation){
        employmentDetails.fillEmploymentDetails(employerName,occupation);}
    public void fillIndividualFinancialDetails(FinancialDetailsData data){financialDetails.fillIndividualFinancialDetails(data);}
    public void fillCorporateFinancialDetails(FinancialDetailsData data){financialDetails.fillCorporateFinancialDetails(data);}
    public void fillIndividualOtherDetails(OtherDetailsData data){otherDetails.fillIndividualOtherDetails(data);}
    public void fillCorporateOtherDetails(OtherDetailsData data){otherDetails.fillCorpOtherDetails(data);}
    public void fillPromoDetails(String promoCode, String promoExpireDate){promotionDetails.fillPromoDetails(promoCode,promoExpireDate);}
    public void fillIdentityDetails(IdentityDetailsData data){identityDetails.fillIdentityDetials(data);}
    public void fillRepresentativeDetails(List<RepresentativeDetailsData> data){representativeDetails.fillMultipleRepresentativeDetails(data);}




    private static final By MENU_CUSTOMER_REGISTRATION = By.xpath("//span[text()='Customer Registration']");
    private static final By BTN_NEW = By.xpath("//button[text()=' New ']");
    private static final By BTN_SAVE = By.xpath("//button[normalize-space()='Save']");
    private static final By BTN_APPROVE = By.xpath("//button[normalize-space()='Approve']");
    private static final By BTN_PRINT = By.xpath("//button[normalize-space()='Print']");
    private static final By BTN_DEACTIVATE = By.xpath("//button[normalize-space()='Deactivate']");
    private static final By KEBAB_MENU = By.id("moreOptionsDropdown");
    private static final By BTN_EXPAND = By.xpath("//a[normalize-space()='Expand All']");
    private static final By BTN_CONFIRMATION_SAVE = By.xpath("//button[@class='btn btn-filled fs-medium d-inline-flex align-items-center'][contains(normalize-space(),'Save')]");
    private static final By BTN_CONFIRMATION_APPROVE = By.xpath("//button[@class='btn btn-filled fs-medium d-inline-flex align-items-center'][contains(normalize-space(),'Approve')]");
    private static final By BTN_CONFIRMATION_CANCEL = By.xpath("//button[@class='btn btn-outline fs-medium d-inline-flex align-items-center ng-star-inserted'][contains(normalize-space(),'Cancel')]");
    private static final By BTN_IND_CUSTOMER_TYPE = By.xpath("//input[@id='type-I']");
    private static final By BTN_CORP_CUSTOMER_TYPE = By.xpath("//input[@id='type-C']");
    private static final By BTN_VENDOR_CUSTOMER_TYPE = By.xpath("//input[@id='type-V']");


    public void getCustomerRegistrationMenu(){
        click(MENU_CUSTOMER_REGISTRATION, CLICKABLE, "Register Button");
    }
    public void clickNewButton(){
        click(BTN_NEW, CLICKABLE, "New Button");
    }
    public void clickSaveButton(){
        click(BTN_SAVE, CLICKABLE, "Save Button");
    }
    public void clickApproveButton(){
        waitForNgxSpinner();
        click(BTN_APPROVE, CLICKABLE, "Approve Button");
    }
    public void clickPrintButton(){
        click(BTN_PRINT, CLICKABLE, "Print Button");
    }
    public void clickDeactivateButton(){
        click(BTN_DEACTIVATE, CLICKABLE, "Deactivate Button");
    }
    public void clickKebabMenu(){
        click(KEBAB_MENU,VISIBLE, "Kebab Menu");
    }
    public void clickExpandButton(){
        click(BTN_EXPAND, CLICKABLE, "Expand");
        waitForSleep(300);
    }
    public void clickConfirmationSaveButton(){
        click(BTN_CONFIRMATION_SAVE, CLICKABLE);
        waitForNgxSpinner();
    }
    public void clickConfirmationApproveButton(){
        click(BTN_CONFIRMATION_APPROVE, CLICKABLE);
        waitForNgxSpinner();
    }
    public void clickConfirmationCancelButton(){
        click(BTN_CONFIRMATION_CANCEL, CLICKABLE);
    }
    public void selectIndividualCustomerType(){click(BTN_IND_CUSTOMER_TYPE, CLICKABLE);}
    public void selectCorporateCustomerType(){
        click(BTN_CORP_CUSTOMER_TYPE, CLICKABLE);
    }
    public void selectVendorCustomnerType(){click(BTN_VENDOR_CUSTOMER_TYPE, CLICKABLE);}
}

