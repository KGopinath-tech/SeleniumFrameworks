package com.cinque.tests;

import com.cinque.annotations.FrameworkAnnotation;
import com.cinque.config.Configfactory;
import com.cinque.pages.FCPurchaseSalePage;
import com.cinque.pages.LoginPage;
import com.cinque.testdata.FCPurchaseSaleTestData;
import com.cinque.testdata.mapper.fcpurchasesalemapper.AmountDetailsMapper;
import com.cinque.testdata.mapper.fcpurchasesalemapper.CustomerDetailsMapper;
import com.cinque.testdata.mapper.fcpurchasesalemapper.OtherDetailsMapper;
import com.cinque.testdata.mapper.fcpurchasesalemapper.PaymentDetailsMapper;
import com.cinque.utils.DataProviderUtils;
import com.cinque.utils.MessageUtils;
import org.testng.annotations.Test;

public class FCPurchaseSaleTest extends BaseTest{

    @FrameworkAnnotation(category = {"Funtional"}, author = "Gopinath")
    @Test(dataProvider = "getFCPurchaseSaleData", dataProviderClass = DataProviderUtils.class)
    public void initiateFCPurchaseSale(FCPurchaseSaleTestData testData){
        LoginPage login = new LoginPage();
        login.loginToSymexApplication(testData.getUsername(), testData.getPassword());
        login.selectBranch(Configfactory.getConfig().entitySelection());
        login.clickContinue();

        FCPurchaseSalePage fcPurchaseSalePage = new FCPurchaseSalePage();
        fcPurchaseSalePage.getFCPurchaseSalePage();

        fcPurchaseSalePage.fillCustomerDetails(CustomerDetailsMapper.map(testData));
        fcPurchaseSalePage.fillAmountDetails(AmountDetailsMapper.map(testData));
        fcPurchaseSalePage.fillPaymentDetails(PaymentDetailsMapper.map(testData));
        fcPurchaseSalePage.fillOtherDetails(OtherDetailsMapper.map(testData));

        fcPurchaseSalePage.clickOnSaveButton();
        fcPurchaseSalePage.clickOnApproveButton();
        MessageUtils.validateMessages(testData.getToastType(), testData.getExpectedMessage());


    }

}
