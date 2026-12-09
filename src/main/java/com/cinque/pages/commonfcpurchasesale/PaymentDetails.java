package com.cinque.pages.commonfcpurchasesale;

import com.cinque.testdata.DTO.fcpurchasesaledata.PaymentDetailsData;
import org.openqa.selenium.By;
import static com.cinque.enums.WaitType.*;
import static com.cinque.utils.SeleniumUtils.*;

public class PaymentDetails {

    private static final By DRP_MODE_OF_PAY = By.id("ModeOfPay");
    private static final By TXT_COMMISSION = By.id("Commission");
    private static final By TXT_DISCOUNT = By.id("Discount");
    private static final By TXT_VAT_PERCENTAGE = By.xpath("//label[normalize-space()='VAT Rate(%)']/preceding-sibling::*");
    private static final By TXT_VAT_AMOUNT = By.xpath("//label[normalize-space()='VAT Amount']/preceding-sibling::*");
    private static final By TXT_NET_AMOUNT = By.xpath("//label[normalize-space()='Net Amount']/preceding-sibling::*");
    private static final By TXT_CASH_AMOUNT_PAID = By.xpath("//label[normalize-space()='Cash Amount Paid']/preceding-sibling::*");
    private static final By TXT_CASH_AMOUNT_RECEIVED = By.xpath("//label[normalize-space()='Amount Received']/preceding-sibling::*");

    //Purchase - Cheque Paymode
    private static final By DRP_CHEQUE_BANK = By.id("PBank");
    private static final By DRP_CHEQUE_NO = By.id("PChequeNo");
    private static final By TXT_CHEQUE_BOOK = By.id("PChequeBookNo");
    private static final By CLD_CHEQUE_DATE = By.xpath("//label[normalize-space()='Cheque Date']/preceding-sibling::*//input");
    private static final By TXT_CHEQUE_AMOUNT = By.xpath("//label[normalize-space()='Cheque Amount']/preceding-sibling::*");

    //Purchase/Sale - Bank Transfer/Credit
    private static final By DRP_BANK = By.id("AccountNumber");
    private static final By TXT_BANK_AMOUNT = By.id("Amount");

    //Sale - Cheque Paymode
    private static final By TXT_CHEQUE_BANK1 = By.id("RBank1");
    private static final By TXT_CHEQUE_NO1 = By.id("RChequeNo1");
    private static final By CLD_RECEIVE_CHEQUE_DATE1 = By.xpath("//label[normalize-space()='Receive Cheque Due Date1']/preceding-sibling::*//input");
    private static final By TXT_CHEQUE_RECEIVE_AMOUNT1 = By.id("RAmount1");
    private static final By TXT_CHEQUE_BANK2 = By.id("RBank2");
    private static final By TXT_CHEQUE_NO2 = By.id("RChequeNo2");
    private static final By CLD_RECEIVE_CHEQUE_DATE2 = By.xpath("//label[normalize-space()='Receive Cheque Due Date2']/preceding-sibling::*//input");
    private static final By TXT_CHEQUE_RECEIVE_AMOUNT2 = By.id("RAmount2");
    private static final By TXT_CHEQUE_BANK3 = By.id("RBank3");
    private static final By TXT_CHEQUE_NO3 = By.id("RChequeNo3");
    private static final By CLD_RECEIVE_CHEQUE_DATE3 = By.xpath("//label[normalize-space()='Receive Cheque Due Date3']/preceding-sibling::*//input");
    private static final By TXT_CHEQUE_RECEIVE_AMOUNT3 = By.id("RAmount3");

    private void selectModeOfPayment(String modeOfPayment) {selectDropdownWithRetry(DRP_MODE_OF_PAY,  modeOfPayment);}
    private void enterCommission(String commission){ sendKeys(TXT_COMMISSION, commission, CLICKABLE, "Commission");}
    private void enterDiscount(String discount){ sendKeys(TXT_DISCOUNT, discount, CLICKABLE, "Discount");}

    private void selectBankAccount(String account){ selectDropdownWithRetry(DRP_BANK, account);}

    private void selectChequeBank(String bank){ selectDropdownWithRetry(DRP_CHEQUE_BANK, bank);}
    private void selectChequeNo(String chequeNo){ selectDropdownWithRetry(DRP_CHEQUE_NO, chequeNo);}
    private void selectChequeDate(String date){ sendKeys(CLD_CHEQUE_DATE,  date, CLICKABLE, "Cheque Date");}

    private void fillChequeBank1(String bank){ sendKeys(TXT_CHEQUE_BANK1, bank, CLICKABLE, "Cheque Bank 1");}
    private void fillChequeNo1(String chequeNo){ sendKeys(TXT_CHEQUE_NO1,  chequeNo, CLICKABLE, "Cheque No 1");}
    private void fillChequeDate1(String date){ sendKeys(CLD_RECEIVE_CHEQUE_DATE1, date, CLICKABLE, "Cheque Date 1");}
    private void fillChequeAmount1(String amount){ sendKeys(TXT_CHEQUE_RECEIVE_AMOUNT1,  amount, CLICKABLE, "Cheque Amount");}
    private void fillChequeBank2(String bank){ sendKeys(TXT_CHEQUE_BANK2,  bank, CLICKABLE, "Cheque Bank 2");}
    private void fillChequeNo2(String chequeNo){ sendKeys(TXT_CHEQUE_NO2,  chequeNo, CLICKABLE, "Cheque No 2");}
    private void fillChequeDate2(String date){ sendKeys(CLD_RECEIVE_CHEQUE_DATE2,  date, CLICKABLE, "Cheque Date 2");}
    private void fillChequeAmount2(String amount){ sendKeys(TXT_CHEQUE_RECEIVE_AMOUNT2,   amount, CLICKABLE, "Cheque Amount 2");}
    private void fillChequeBank3(String bank){ sendKeys(TXT_CHEQUE_BANK3,   bank, CLICKABLE, "Cheque Bank 3");}
    private void fillChequeNo3(String chequeNo){ sendKeys(TXT_CHEQUE_NO3,   chequeNo, CLICKABLE, "Cheque No 3");}
    private void fillChequeDate3(String date){ sendKeys(CLD_RECEIVE_CHEQUE_DATE3,   date, CLICKABLE, "Cheque Date 3");}
    private void fillChequeAmount3(String amount){ sendKeys(TXT_CHEQUE_RECEIVE_AMOUNT3,    amount, CLICKABLE, "Cheque Amount 3");}

    public void fillPaymentDetails(PaymentDetailsData data){
        if(data.getModeOfPayment().equalsIgnoreCase("Cash")){
            selectModeOfPayment(data.getModeOfPayment());
            if(isNotBlank(data.getCommission())){
                enterCommission(data.getCommission());
            }
            if(isNotBlank(data.getDiscount())){
                enterDiscount(data.getDiscount());
            }
        } else if (data.getModeOfPayment().equalsIgnoreCase("Bank Transfer")) {
            selectModeOfPayment(data.getModeOfPayment());
            if(isNotBlank(data.getCommission())){
                enterCommission(data.getCommission());
            }
            if(isNotBlank(data.getDiscount())){
                enterDiscount(data.getDiscount());
            }
            selectBankAccount(data.getAccount());
        }
        // Cheque Purchase - based on Cheque Bank dropdown selction on the screen
        else if (data.getModeOfPayment().equalsIgnoreCase("Cheque")) {
            selectModeOfPayment(data.getModeOfPayment());
            if(isDisplayed(DRP_CHEQUE_BANK)){
                if(isNotBlank(data.getCommission())){
                    enterCommission(data.getCommission());
                }
                if(isNotBlank(data.getDiscount())){
                    enterDiscount(data.getDiscount());
                }
                selectChequeBank(data.getChequeBank());
                selectChequeNo(data.getChequeNumber());
                selectChequeDate(data.getChequeDate());
            }
            else{
                if(isNotBlank(data.getCommission())){
                    enterCommission(data.getCommission());
                }
                if(isNotBlank(data.getDiscount())){
                    enterDiscount(data.getDiscount());
                }
                fillChequeBank1(data.getChequeReceiveBank1());
                fillChequeNo1(data.getChequeReceiveNo1());
                fillChequeDate1(data.getChequeReceiveDate1());
                fillChequeAmount1(data.getChequeReceiveAmount1());

                if(isNotBlank(data.getChequeReceiveBank2())){
                    fillChequeBank2(data.getChequeReceiveBank2());
                    fillChequeNo2(data.getChequeReceiveNo2());
                    fillChequeDate2(data.getChequeReceiveDate2());
                    fillChequeAmount2(data.getChequeReceiveAmount2());
                }
                if(isNotBlank(data.getChequeReceiveBank3())){
                    fillChequeBank3(data.getChequeReceiveBank3());
                    fillChequeNo3(data.getChequeReceiveNo3());
                    fillChequeDate3(data.getChequeReceiveDate3());
                    fillChequeAmount3(data.getChequeReceiveAmount3());
                }


            }

        }
    }
}
