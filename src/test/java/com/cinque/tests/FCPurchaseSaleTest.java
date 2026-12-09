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
    public void initiateFCPurchaseSaleTest(FCPurchaseSaleTestData testData){
        LoginPage login = new LoginPage();
        login.loginToSymexApplication(testData.getUsername(), testData.getPassword());
        login.selectBranch(Configfactory.getConfig().entitySelection());
        login.clickContinue();

        FCPurchaseSalePage fcPurchaseSalePageage = new FCPurchaseSalePage();
        fcPurchaseSalePageage.getFCPurchaseSalePage();

        fcPurchaseSalePageage.fillCustomerDetails(CustomerDetailsMapper.map(testData));
        fcPurchaseSalePageage.fillAmountDetails(AmountDetailsMapper.map(testData));
        fcPurchaseSalePageage.fillPaymentDetails(PaymentDetailsMapper.map(testData));
        fcPurchaseSalePageage.fillOtherDetails(OtherDetailsMapper.map(testData));

        fcPurchaseSalePageage.clickOnSaveButton();
        fcPurchaseSalePageage.clickOnApproveButton();
        MessageUtils.validateMessages(testData.getToastType(), testData.getExpectedMessage());


    }

}
