package com.cinque.pages.commonfcpurchasesale;

import com.cinque.driver.DriverManager;
import com.cinque.reports.ExtentLogger;
import com.cinque.testdata.DTO.fcpurchasesaledata.AmountDetailsData;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;

import static com.cinque.enums.WaitType.*;
import static com.cinque.utils.MessageUtils.*;
import static com.cinque.utils.SeleniumUtils.*;

public class AmountAndRates {

    private static final By DRP_EXCHANGE_TYPE = By.xpath("//div[normalize-space()='Type']");
    private static final By DRP_CURRENCY = By.xpath("//div[normalize-space()='Currency']");
    private static final By TXT_FC_AMOUNT = By.xpath("//input[@id='FCAmount']");
    private static final By TXT_RATE = By.xpath("//input[@id='Rate']");
    private static final By TXT_LC_AMOUNT = By.xpath("//input[@id='LCAmount']");
    private static final By BTN_ADD = By.xpath("//button[@class='btn btn-sm rounded-circle p-0 add-icon-btn btn-animation']");
    private static final By BTN_ERASER = By.xpath("//button[contains(@class,'erase-icon-btn btn-animation')]");

    private void selectExchangeType(String type){ selectDropdownWithRetry(DRP_EXCHANGE_TYPE, type);}
    private void selectCurrency(String currency){ selectDropdownWithRetry(DRP_CURRENCY, currency); }
    private void enterFCAmount(String amount){sendAmount(TXT_FC_AMOUNT, amount, CLICKABLE, "FC Amount");}
    private void enterExchangeRate(String rate){ sendKeys(TXT_RATE, rate, CLICKABLE, "ExchangeRate" );}
    private void enterLCAmount(String amount){ sendKeys(TXT_LC_AMOUNT,  amount, CLICKABLE, "LC Amount" );}
    private void clickAdd(){ click(BTN_ADD,  CLICKABLE); }
    private void clickErase(){ click(BTN_ERASER,  CLICKABLE); }

    public void enterAmountDetails(AmountDetailsData data){
        selectExchangeType(data.getExchangetype());
        selectCurrency(data.getCurrency());
        waitForNgxSpinner();
        if(isNotBlank(data.getFcamount())){
            enterFCAmount(data.getFcamount());
            waitForSleep(500);
        }
        if(isNotBlank(data.getRate())){
            enterExchangeRate(data.getRate());
        }
        if(isNotBlank(data.getLcamount())){
            enterLCAmount(data.getLcamount());
            waitForNgxSpinner();
        }
        clickAdd();
        waitForSleep(2000);
        waitForNgxSpinner();
    }
}
