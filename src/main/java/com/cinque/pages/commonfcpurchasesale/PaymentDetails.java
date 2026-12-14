package com.cinque.pages.commonfcpurchasesale;

import com.cinque.driver.DriverManager;
import com.cinque.testdata.DTO.fcpurchasesaledata.PaymentDetailsData;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import static com.cinque.enums.WaitType.*;
import static com.cinque.utils.MessageUtils.waitForNgxSpinner;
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
    private static final By TXT_CHEQUE_BANK1 = By.xpath("//input[@id='RBank1']");
    private static final By TXT_CHEQUE_NO1 = By.xpath("//input[@id='RChequeNo1']");
    private static final By CLD_RECEIVE_CHEQUE_DATE1 = By.xpath("//label[normalize-space()='Receive Cheque Due Date1']/preceding-sibling::*//input");
    private static final By TXT_CHEQUE_RECEIVE_AMOUNT1 = By.xpath("//input[@id='RAmount1']");
    private static final By TXT_CHEQUE_BANK2 = By.xpath("//input[@id='RBank2']");
    private static final By TXT_CHEQUE_NO2 = By.xpath("//input[@id='RChequeNo2']");
    private static final By CLD_RECEIVE_CHEQUE_DATE2 = By.xpath("//label[normalize-space()='Receive Cheque Due Date2']/preceding-sibling::*//input");
    private static final By TXT_CHEQUE_RECEIVE_AMOUNT2 = By.xpath("//input[@id='RAmount2']");
    private static final By TXT_CHEQUE_BANK3 = By.xpath("//input[@id='RBank3']");
    private static final By TXT_CHEQUE_NO3 = By.xpath("//input[@id='RChequeNo3']");
    private static final By CLD_RECEIVE_CHEQUE_DATE3 = By.xpath("//label[normalize-space()='Receive Cheque Due Date3']/preceding-sibling::*//input");
    private static final By TXT_CHEQUE_RECEIVE_AMOUNT3 = By.xpath("//input[@id='RAmount3']");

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

    public void fillPaymentDetails(PaymentDetailsData data) {
        String mode = Objects.toString(data.getModeOfPayment(), "").trim();
        boolean cash = "Cash".equalsIgnoreCase(mode);
        boolean bankTransfer = "Bank Transfer".equalsIgnoreCase(mode);

        if (!cash && !bankTransfer && !"Cheque".equalsIgnoreCase(mode)) {
            throw new IllegalArgumentException("Unsupported Mode Of Pay in Excel: '" + mode + "'");
        }

        selectModeOfPayment(mode);

        if (isNotBlank(data.getCommission())) {
            enterCommission(data.getCommission());
        }
        if (isNotBlank(data.getDiscount())) {
            enterDiscount(data.getDiscount());
        }

        if (cash) {
            return;
        }
        if (bankTransfer) {
            selectBankAccount(data.getAccount());
            return;
        }

        if (waitForChequeForm() == ChequeForm.ISSUE) {
            selectChequeBank(data.getChequeBank());
            selectChequeNo(data.getChequeNumber());
            selectChequeDate(data.getChequeDate());
        } else {
            fillReceivedCheques(data);
        }
    }
    private enum ChequeForm { ISSUE, RECEIVE }

    private static final int LC_DECIMALS = 2; // AED
    private static final By PAYMENT_NET_AMOUNT = By.xpath(
            "//app-text-box[@id='NetAmount']//input[not(@type='hidden')]");

    private static final By CHEQUE_BANK_CONTROLS = By.xpath(
            "(//div[normalize-space()='Cheque Bank'][not(.//div[normalize-space()='Cheque Bank'])]"
                    + " | //input[@id='RBank1' and not(@readonly)])"
                    + "[not(ancestor-or-self::*[@disabled or @aria-disabled='true'"
                    + " or contains(concat(' ', normalize-space(@class), ' '), ' p-disabled ')])]");

    private ChequeForm waitForChequeForm() {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(5))
                .ignoring(StaleElementReferenceException.class)
                .withMessage("Expected one active bank field: Cheque Bank or Receive Cheque Bank1.")
                .until(driver -> {
                    boolean canIssue = false;
                    boolean canReceive = false;
                    for (WebElement field : driver.findElements(CHEQUE_BANK_CONTROLS)) {
                        if (!field.isDisplayed() || !field.isEnabled()) {
                            continue;
                        }
                        if ("RBank1".equals(field.getDomAttribute("id"))) {
                            canReceive = true;
                        } else {
                            canIssue = true;
                        }
                    }

                    if (canIssue == canReceive) {
                        return null; // Both or neither are ready. Poll again.
                    }
                    return canIssue ? ChequeForm.ISSUE : ChequeForm.RECEIVE;
                });
    }
    private void fillReceivedCheques(PaymentDetailsData data) {
        boolean hasCheque2 = isNotBlank(data.getChequeReceiveBank2());
        boolean hasCheque3 = isNotBlank(data.getChequeReceiveBank3());

        List<String> excelAmounts = new ArrayList<>(3);
        excelAmounts.add(data.getChequeReceiveAmount1());
        if (hasCheque2) {
            excelAmounts.add(data.getChequeReceiveAmount2());
        }
        if (hasCheque3) {
            excelAmounts.add(data.getChequeReceiveAmount3());
        }

        fillChequeBank1(data.getChequeReceiveBank1());
        fillChequeNo1(data.getChequeReceiveNo1());
        fillChequeDate1(data.getChequeReceiveDate1());

        BigDecimal net = readPaymentNetAmount();
        Iterator<BigDecimal> amounts = allocateChequeAmounts(net, excelAmounts).iterator();
        fillChequeAmount1(amounts.next().toPlainString());

        if (hasCheque2) {
            fillChequeBank2(data.getChequeReceiveBank2());
            fillChequeNo2(data.getChequeReceiveNo2());
            fillChequeDate2(data.getChequeReceiveDate2());
            fillChequeAmount2(amounts.next().toPlainString());
        }
        if (hasCheque3) {
            fillChequeBank3(data.getChequeReceiveBank3());
            fillChequeNo3(data.getChequeReceiveNo3());
            fillChequeDate3(data.getChequeReceiveDate3());
            fillChequeAmount3(amounts.next().toPlainString());
        }

        BigDecimal finalNet = readPaymentNetAmount();
        if (net.compareTo(finalNet) != 0) {
            throw new IllegalStateException("Net Amount changed from " + net + " to " + finalNet
                    + " during cheque entry. Wait for fee recalculation before allocating amounts.");
        }
    }
    private BigDecimal readPaymentNetAmount() {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(5))
                .ignoring(StaleElementReferenceException.class)
                .withMessage("Payment Details Net Amount has no displayed value.")
                .until(driver -> {
                    WebElement input = driver.findElement(PAYMENT_NET_AMOUNT);
                    String value = input.getDomProperty("value");
                    return input.isDisplayed() && isNotBlank(value) ? parseLcAmount(value) : null;
                });
    }

    private static List<BigDecimal> allocateChequeAmounts(BigDecimal net, List<String> excelAmounts) {
        if (net.signum() <= 0) {
            throw new IllegalStateException("Cannot allocate positive cheques for a Net Amount of " + net);
        }
        if (excelAmounts.size() == 1) {
            return List.of(net);
        }

        List<BigDecimal> amounts = new ArrayList<>(excelAmounts.size());
        BigDecimal remaining = net;
        int blanks = 0;
        for (String raw : excelAmounts) {
            if (raw == null || raw.isBlank()) {
                amounts.add(null);
                blanks++;
            } else {
                BigDecimal fixed = parseLcAmount(raw);
                if (fixed.signum() <= 0) {
                    throw new IllegalArgumentException("A supplied cheque amount must be positive: " + raw);
                }
                amounts.add(fixed);
                remaining = remaining.subtract(fixed);
            }
        }

        if (blanks == 0 && remaining.signum() != 0) {
            throw new IllegalArgumentException("Excel cheques total " + net.subtract(remaining)
                    + " but Payment Details Net Amount is " + net);
        }
        if (blanks > 0 && remaining.compareTo(BigDecimal.valueOf(blanks, LC_DECIMALS)) < 0) {
            throw new IllegalArgumentException("Only " + remaining + " is left for " + blanks
                    + " blank cheque amount(s). Each needs at least one fils.");
        }

        for (int i = 0; i < amounts.size(); i++) {
            if (amounts.get(i) == null) {
                BigDecimal share = remaining.divide(BigDecimal.valueOf(blanks), LC_DECIMALS, RoundingMode.DOWN);
                amounts.set(i, share);
                remaining = remaining.subtract(share);
                blanks--;
            }
        }
        return amounts;
    }

    private static BigDecimal parseLcAmount(String raw) {
        String text = raw.trim();
        if (text.contains(",") && !text.matches("[+-]?\\d{1,3}(,\\d{3})+(\\.\\d+)?")) {
            throw new IllegalArgumentException("Use a decimal point and valid thousands grouping: " + raw);
        }
        try {
            return new BigDecimal(text.replace(",", ""))
                    .setScale(LC_DECIMALS, RoundingMode.UNNECESSARY);
        } catch (NumberFormatException | ArithmeticException ex) {
            throw new IllegalArgumentException("Expected an AED amount with up to two decimal places: " + raw, ex);
        }
    }
}
