package com.iddx.test.suites;

import com.iddx.BaseTest;
import com.iddx.constant.GlobalConstant;
import com.iddx.test.pageaction.TradingPage;
import org.junit.Assert;
import org.junit.Test;

public class SellCoinTest extends BaseTest {
    @Test
    public void createSellOpenOrderCoin() {
        TradingPage tradingPage = new TradingPage();
        webDriver.get(GlobalConstant.MAIN_DASHBOARD);


        if (!tradingPage.isUserLoggedIn()) {
            tradingPage.quickLogin("trader@crypto.id");
            Assert.assertTrue(tradingPage.isUserLoggedIn());
        }

        // Buy First
        GlobalConstant.TRADING_ACTION action = GlobalConstant.TRADING_ACTION.BUY;

        String coinPair = "USDT/IDR";
        tradingPage.selectCoin(coinPair);

        int orderPrice = tradingPage.getLastPrice() + 10;
        int orderAmount = 5;

        tradingPage.goToTradingTab(action);
        tradingPage.tradeCoinByAmount(action, orderPrice, orderAmount);

        tradingPage.dismissAllToasts();

        // Then SELL
        GlobalConstant.TRADING_ACTION actionSell = GlobalConstant.TRADING_ACTION.SELL;
        orderPrice = tradingPage.getLastPrice();
        orderAmount = 2;

        tradingPage.goToTradingTab(actionSell);
        tradingPage.tradeCoinByAmount(actionSell, orderPrice, orderAmount);



    }
}
