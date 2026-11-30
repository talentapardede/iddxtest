package com.iddx.test.suites;

import com.iddx.BaseTest;
import com.iddx.constant.GlobalConstant;
import com.iddx.test.pageaction.TradingPage;
import lombok.Setter;
import lombok.extern.java.Log;
import org.junit.Assert;
import org.junit.Test;
import org.testng.asserts.SoftAssert;

@Setter
@Log
public class BuyCoinTest extends BaseTest {
    // TODO: keep login and driver information, so it doesn't need to keep open browser and login again

    @Test
    public void verifyDashboardComponent(){
        log.info("Viewing Trading Dashboard");
        TradingPage tradingPage = new TradingPage();
        SoftAssert softly = new SoftAssert();

        webDriver.get(GlobalConstant.MAIN_DASHBOARD);


        softly.assertTrue(tradingPage.isFaucetButtonDisplayed());
        softly.assertTrue(tradingPage.isLoginButtonDisplayed());
        softly.assertTrue(tradingPage.isLogoTitleDisplayed());
        softly.assertTrue(tradingPage.isWidgetPortfolioDisplayed());

        softly.assertTrue(tradingPage.isCoinSelectorDisplayed());
        softly.assertTrue(tradingPage.isCoinNameDisplayed());

        softly.assertTrue(tradingPage.isAllButtonTimeFrameDisplayed());
        softly.assertTrue(tradingPage.isMarketTickerBarDisplayed());
        softly.assertTrue(tradingPage.isOrdersTableDisplayed());
    }

    @Test
    public void createMatchBuyOrderCoin(){
        log.info("Viewing Trading Dashboard");
        TradingPage tradingPage = new TradingPage();
        webDriver.get(GlobalConstant.MAIN_DASHBOARD);

        GlobalConstant.TRADING_ACTION action = GlobalConstant.TRADING_ACTION.BUY;

        if(!tradingPage.isUserLoggedIn()){
            tradingPage.quickLogin("trader@crypto.id");
            Assert.assertTrue(tradingPage.isUserLoggedIn());
        }

        String coinPair = "USDT/IDR";
        tradingPage.selectCoin(coinPair);
        Assert.assertEquals(coinPair, tradingPage.getCurrentCoinDisplayed());

        int orderPrice = tradingPage.getLastPrice() + 1;
        int orderAmount = 1;

        tradingPage.goToTradingTab(action);
        Assert.assertTrue(tradingPage.isOnBuyTab());

        tradingPage.tradeCoinByAmount(action, orderPrice, orderAmount);
        Assert.assertTrue("Order created toast is not displayed or message is not match", tradingPage.verifyOrderCreated(action, orderAmount, coinPair));

        Assert.assertTrue("Not found in order history", tradingPage.verifyOrderInHistory(coinPair, action, orderAmount, orderPrice));
    }

    @Test
    public void createBuyOpenOrderCoin(){
        TradingPage tradingPage = new TradingPage();
        webDriver.get(GlobalConstant.MAIN_DASHBOARD);

        GlobalConstant.TRADING_ACTION action = GlobalConstant.TRADING_ACTION.BUY;

        if(!tradingPage.isUserLoggedIn()){
            tradingPage.quickLogin("trader@crypto.id");
            Assert.assertTrue(tradingPage.isUserLoggedIn());
        }

        String coinPair = "USDT/IDR";
        tradingPage.selectCoin(coinPair);
        Assert.assertEquals(coinPair, tradingPage.getCurrentCoinDisplayed());

        int orderPrice = tradingPage.getLastPrice() - 100;
        int orderAmount = 1;

        tradingPage.goToTradingTab(action);
        Assert.assertTrue(tradingPage.isOnBuyTab());

        tradingPage.tradeCoinByAmount(action, orderPrice, orderAmount);
        Assert.assertTrue("Order created toast is not displayed or message is not match", tradingPage.verifyOrderCreated(action, orderAmount, coinPair));

        Assert.assertTrue("Not found in order history", tradingPage.verifyOrderInOpenOrders(coinPair, action, orderAmount, orderPrice));
    }

    @Test
    public void invalidAmountOrder(){
        TradingPage tradingPage = new TradingPage();
        webDriver.get(GlobalConstant.MAIN_DASHBOARD);

        GlobalConstant.TRADING_ACTION action = GlobalConstant.TRADING_ACTION.BUY;

        if(!tradingPage.isUserLoggedIn()){
            tradingPage.quickLogin("trader@crypto.id");
            Assert.assertTrue(tradingPage.isUserLoggedIn());
        }

        String coinPair = "USDT/IDR";
        tradingPage.selectCoin(coinPair);
        Assert.assertEquals(coinPair, tradingPage.getCurrentCoinDisplayed());

        int orderPrice = tradingPage.getLastPrice() - 100;
        int orderAmount = 0;

        tradingPage.goToTradingTab(action);
        Assert.assertTrue(tradingPage.isOnBuyTab());

        tradingPage.tradeCoinByAmount(action, orderPrice, orderAmount);
        Assert.assertTrue(tradingPage.verifyOrderFailed("Masukkan jumlah aset yang valid."));

    }

    @Test
    public void insufficientBalance(){
        TradingPage tradingPage = new TradingPage();
        webDriver.get(GlobalConstant.MAIN_DASHBOARD);

        GlobalConstant.TRADING_ACTION action = GlobalConstant.TRADING_ACTION.BUY;

        if(!tradingPage.isUserLoggedIn()){
            tradingPage.quickLogin("trader@crypto.id");
            Assert.assertTrue(tradingPage.isUserLoggedIn());
        }

        String coinPair = "USDT/IDR";
        tradingPage.selectCoin(coinPair);
        Assert.assertEquals(coinPair, tradingPage.getCurrentCoinDisplayed());

        int orderPrice = tradingPage.getLastPrice();
        int orderAmount = 10000000;

        tradingPage.goToTradingTab(action);
        Assert.assertTrue(tradingPage.isOnBuyTab());

        tradingPage.tradeCoinByAmount(action, orderPrice, orderAmount);
        Assert.assertTrue(tradingPage.verifyOrderFailed("Saldo IDR tidak mencukupi"));

    }
}
