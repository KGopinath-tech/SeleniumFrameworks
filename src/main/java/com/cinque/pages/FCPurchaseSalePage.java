package com.cinque.pages;

import static com.cinque.enums.WaitType.*;
import com.cinque.pages.commonfcpurchasesale.AmountAndRates;
import com.cinque.pages.commonfcpurchasesale.CustomerDetailsComponents;
import com.cinque.pages.commonfcpurchasesale.OtherDetails;
import com.cinque.pages.commonfcpurchasesale.PaymentDetails;
import com.cinque.pages.sideMenuComponent.SidebarMenuComponent;
import com.cinque.testdata.DTO.fcpurchasesaledata.AmountDetailsData;
import com.cinque.testdata.DTO.fcpurchasesaledata.CustomerDetailsData;
import com.cinque.testdata.DTO.fcpurchasesaledata.OtherDetailsData;
import com.cinque.testdata.DTO.fcpurchasesaledata.PaymentDetailsData;
import org.openqa.selenium.By;

import static com.cinque.utils.MessageUtils.*;
import static com.cinque.utils.SeleniumUtils.*;

public class FCPurchaseSalePage {

    private final SidebarMenuComponent sideBarMenuComponent = new SidebarMenuComponent();
    public void getFCPurchaseSalePage(){ sideBarMenuComponent.getFCPurchaseSaleMenu();}

    private final AmountAndRates amountComponents = new AmountAndRates();
    private final CustomerDetailsComponents customerComponents = new CustomerDetailsComponents();
    private final PaymentDetails paymentComponents = new PaymentDetails();
    private final OtherDetails otherComponents = new OtherDetails();

    public void fillCustomerDetails(CustomerDetailsData data){ customerComponents.fillRemitterDetails(data); }
    public void fillAmountDetails(AmountDetailsData data){ amountComponents.enterAmountDetails(data); }
    public void fillPaymentDetails(PaymentDetailsData data){ paymentComponents.fillPaymentDetails(data); }
    public void fillOtherDetails(OtherDetailsData data){ otherComponents.fillOtherDetails(data); }

    private static final By BTN_SAVE = By.xpath("//button[normalize-space()='Save']");
    private static final By BTN_APPROVE = By.xpath("//button[normalize-space()='Approve']");
    private static final By BTN_UPDATE = By.xpath("//button[normalize-space()='Update']");
    private static final By BTN_DELETE = By.xpath("//button[normalize-space()='Delete']");
    private static final By BTN_PRINT = By.xpath("//button[normalize-space()='Print']");
    private static final By BTN_MORE_ACTIONS = By.xpath("//button[normalize-space()='More Actions']");
    private static final By BTN_ADD_DOC = By.xpath("//a[normalize-space()='Add View Doc']");
    private static final By BTN_AUDIT_LOG = By.xpath("//a[normalize-space()='Audit Log']");
    private static final By BTN_VOUCHER_CLOSE = By.xpath("//button[contains(@class,'p-dialog-header-close')]");


    public void clickOnSaveButton(){
        click(BTN_SAVE, CLICKABLE);
        waitForNgxSpinner();
    }
    public void clickOnApproveButton(){
        click(BTN_APPROVE, CLICKABLE);
        waitForNgxSpinner();
        if(isDisplayed(BTN_VOUCHER_CLOSE)){
            click(BTN_VOUCHER_CLOSE, CLICKABLE);
            waitForSleep(250);
            click(BTN_APPROVE, CLICKABLE);
        }
    }

}
