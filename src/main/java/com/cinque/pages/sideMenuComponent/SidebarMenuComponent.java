package com.cinque.pages.sideMenuComponent;

import static com.cinque.enums.WaitType.*;
import static com.cinque.utils.SeleniumUtils.*;
import org.openqa.selenium.By;

public class SidebarMenuComponent {

    //Masters
    private static final By MENU_MASTERS = By.xpath("//*[@class='menu-icon fs-icon-regular fa-solid fa-cogs']");
    private static final By MENU_SIDEBAR = By.xpath("//i[contains(@class,'fa-cogs')]/parent::div");
    private static final By MENU_GENERAL = By.xpath("//div//span[contains(text(),'General')]");
    private static final By MENU_KYC = By.xpath("//span[contains(text(),'KYC')]");
    private static final By MENU_EMPLOYEE = By.xpath("//span[text()='Employee']");

    public void getSideMenu() {
        click(MENU_SIDEBAR, CLICKABLE, "Side Menu");
    }
    public void getMastersMenu(){click(MENU_MASTERS, CLICKABLE);}
    public void getGeneralMenu(){
        click(MENU_GENERAL, CLICKABLE,"General Menu");
    }
    public void getKYCMenu(){click(MENU_KYC, CLICKABLE,"KYC Menu");}
    public void getEmployee(){
        click(MENU_EMPLOYEE, CLICKABLE,"Employee Menu");
    }

    //KYC
    private static final By MENU_CUSTOMER_REGISTRATION = By.xpath("//span[normalize-space()='Customer Registration']");
    private static final By MENU_ID_MASTER = By.xpath("//span[normalize-space()='ID Master']");

    //Transactions
    private static final By TRANSACTIONS_MENU = By.xpath("//div/i[contains(@class,'fa-credit-card')]");
    private static final By GEN_SPECIAL_RATE_MENU = By.xpath("//*[contains(text(),'Special Rate')]");

    private static final By TXN_OUTWARD_MENU = By.xpath("//div//span[normalize-space()='Outward']");
    private static final By OUT_OUTWARD_REMITTANCE_MENU =
            By.xpath("//span[@class='grand-child-label fs-medium'][normalize-space()='Outward Remittance']");
    private static final By OUT_REFUND_MENU =
            By.xpath("//span[@class='grand-child-label fs-medium'][normalize-space()='Refund / Stop Payment']");
    private static final By OUT_AMENDMENT_MENU =
            By.xpath("//span[@class='grand-child-label fs-medium'][normalize-space()='Amendment']");

    private static final By TXN_INWARD_MENU = By.xpath("//div//span[contains(text(),'Inward')]");
    private static final By IN_INWARD_REMITTANCE_MENU =
            By.xpath("//span[@class='grand-child-label fs-medium'][normalize-space()='Inward Remittance']");
    private static final By IN_INWARD_PAYOUT_MENU =
            By.xpath("//span[@class='grand-child-label fs-medium'][normalize-space()='Payout']");

    private static final By TXN_FOREX_MENU = By.xpath("//div//span[contains(text(),'Forex')]");
    private static final By FOREX_PURCHASE_SALE_MENU = By.xpath("//*[normalize-space()='Purchase/Sale']");
    private static final By FOREX_PURCHASE_MENU = By.xpath("//*[normalize-space()='Purchase']");
    private static final By FOREX_SALE_MENU = By.xpath("//*[normalize-space()='Sale']");
    private static final By FOREX_WHOLESALE_MENU =  By.xpath("//*[normalize-space()='Wholesale']");
    private static final By FOREX_CANCENCELLATION_MENU = By.xpath("//*[normalize-space()='Cancellation']");
    private static final By FOREX_DELIVERY_INTERBRANCH_MENU = By.xpath("//*[normalize-space()='Delivery - Inter Branch']");
    private static final By FOREX_RECEIPT_INTERBRANCH_MENU = By.xpath("//*[normalize-space()='Receipt - Inter Branch']");

    //Cashiers
    private static final By CASHIER_MENU = By.xpath("//div/i[contains(@class,'fa-cash-register')]");
    private static final By CHR_CASHIER_RECEIPT_MENU= By.xpath("//*[normalize-space()='Cashier Receipt']");
    private static final By CHR_CASHIER_PAYMENT_MENU = By.xpath("//*[normalize-space()='Cashier Payment']");
    private static final By CHR_TILL_TRANSFER_MENU = By.xpath("//*[normalize-space()='Till Transfer']");
    private static final By CHR_TILL_RECEIPT_MENU = By.xpath("//*[normalize-space()='Till Receipt']");

    //Customer Service
    private static final By CUSTOMER_SERVICE_MENU = By.xpath("//div/i[contains(@class,'fa-headset')]");
    private static final By FX_HIGHER_APPROVAL_MENU = By.xpath("//*[normalize-space()='Forex Authorization']");
    private static final By FX_SPECIAL_RATE_APPROVAL = By.xpath("//*[normalize-space()='Special Rate Approval']");

    private void getTransactionMenu(){
        click(TRANSACTIONS_MENU, CLICKABLE);
    }
    private void getOutwardMenu(){
        click(TXN_OUTWARD_MENU,  CLICKABLE);
    }
    private void getInwardMenu(){click(TXN_INWARD_MENU,  CLICKABLE);}
    private void getForexMenu(){click(TXN_FOREX_MENU,  CLICKABLE);}

    public void getCustomerRegistrationMenu(){
        getMastersMenu();
        waitForSleep(350);
        getKYCMenu();
        waitForSleep(350);
        click(MENU_CUSTOMER_REGISTRATION,  CLICKABLE);
    }

    public void getSpecialRateScreenMenu(){
        getTransactionMenu();
        waitForSleep(350);
        getGeneralMenu();
        waitForSleep(350);
        click(GEN_SPECIAL_RATE_MENU,  CLICKABLE);
    }
    public void getOutwardRemittanceMenu(){
        getTransactionMenu();
        waitForSleep(350);
        getOutwardMenu();
        waitForSleep(450);
        click(OUT_OUTWARD_REMITTANCE_MENU,  CLICKABLE);
    }
    public void getRefundStopPaymentMenu(){
        getTransactionMenu();
        waitForSleep(350);
        getOutwardMenu();
        waitForSleep(450);
        click(OUT_REFUND_MENU,  CLICKABLE);
    }
    public void getAmendmentMenu(){
        getTransactionMenu();
        waitForSleep(350);
        getOutwardMenu();
        waitForSleep(450);
        click(OUT_AMENDMENT_MENU,  CLICKABLE);
    }
    public void getInwardRemittanceMenu(){
        getTransactionMenu();
        waitForSleep(350);
        getInwardMenu();
        waitForSleep(450);
        click(IN_INWARD_REMITTANCE_MENU,  CLICKABLE);
    }
    public void getFCPurchaseSaleMenu(){
        getTransactionMenu();
        waitForSleep(350);
        getForexMenu();
        waitForSleep(350);
        click(FOREX_PURCHASE_SALE_MENU,  CLICKABLE);
    }

}
