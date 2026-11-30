package com.iddx.test.pageaction;

import com.iddx.BasePage;
import com.iddx.constant.GlobalConstant;
import com.iddx.utils.FindByDynamic;
import lombok.Getter;
import lombok.extern.java.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Log
@Getter
public class TradingPage extends BasePage {
    @FindByDynamic(xpath = "//*[@data-testid='nvbar-logo-title']")
    protected String textPageTitle;

    @FindByDynamic(xpath = "//*[@data-testid='btn-open-pair-selector']")
    protected String buttonPairCoinSelector;

    @FindByDynamic(xpath = "//*[@data-testid='btn-submit-order']")
    protected String buttonSubmitOrder;

    @FindByDynamic(xpath = "//*[@data-testid='navbar-logo-title']")
    protected String spanNavbarLogoTitle;

    @FindByDynamic(xpath = "//*[@data-testid='btn-open-faucet']")
    protected String buttonOpenFaucet;

    @FindByDynamic(xpath = "//*[@data-testid='widget-portfolio']")
    protected String divWidgetPortfolio;

    @FindByDynamic(xpath = "//*[@data-testid='btn-open-login']//span")
    protected String buttonOpenLogin;

    @FindByDynamic(xpath = "//*[@data-testid='modal-login']")
    protected String divModalLogin;

    @FindByDynamic(xpath = "//*[@data-testid='btn-user-profile']")
    protected String buttonUserProfile;

    @FindByDynamic(xpath = "//*[@data-testid='btn-open-pair-selector']")
    protected String buttonOpenPairSelector;

    @FindByDynamic(xpath = "//*[@data-testid='ticker-pair-name']")
    protected String spanTickerPairName;

    @FindByDynamic(xpath = "//*[@data-testid='modal-pair-selector']")
    protected String divModalPairSelector;

    @FindByDynamic(xpath = "//*[@data-testid='input-search-pair']")
    protected String inputSearchPair;

    @FindByDynamic(xpath = "//*[@data-testid='pair-item-%s']")
    protected String buttonPairItem;

    @FindByDynamic(xpath = "//*[@data-testid='ticker-last-price']")
    protected String divTickerLastPrice;

    @FindByDynamic(xpath = "//*[@data-testid='ticker-pair-symbol']")
    protected String spanTickerPairSymbol;

    @FindByDynamic(xpath = "//*[@data-testid='btn-timeframe-%s']")
    protected String buttonTimeframe;

    @FindByDynamic(xpath = "//*[@data-testid='orders-table']")
    protected String divOrdersTable;

    @FindByDynamic(xpath = "//*[@data-testid='tab-side-buy']")
    protected String buttonTabSideBuy;

    @FindByDynamic(xpath = "//*[@data-testid='tab-side-sell']")
    protected String buttonTabSideSell;

    @FindByDynamic(xpath = "//*[@data-testid='input-order-price']")
    protected String inputOrderPrice;

    @FindByDynamic(xpath = "//*[@data-testid='input-order-amount']")
    protected String inputOrderAmount;

    @FindByDynamic(xpath = "//*[contains(text(),'%s')]/parent::button")
    protected String buttonQuickAccount;

    @FindByDynamic(xpath = "//*[@data-testid='toast-notification']")
    protected String toastNotification;

    @FindByDynamic(xpath = "//*[@data-testid='toast-title']")
    protected String toastTitle;

    @FindByDynamic(xpath = "//*[@data-testid='toast-message']")
    protected String toastMessage;

    @FindByDynamic(xpath = "//*[@data-testid='btn-dismiss-toast']")
    protected String buttonDismissToast;

    @FindByDynamic(xpath = "//*[@data-testid='tab-open-orders']")
    protected String buttonTabOpenOrders;

    @FindByDynamic(xpath = "//*[@data-testid='tab-order-history']")
    protected String buttonTabOrderHistory;

    @FindByDynamic(xpath = "//*[@data-testid='orders-table']//tbody/tr")
    protected String trOrderRows;

    // header component can be verified here:
    // logo title, faucet, total amount of portfolio, logged in button, etc

    public Boolean isLogoTitleDisplayed() {
        return verifyIfExist(spanNavbarLogoTitle);
    }

    public Boolean isFaucetButtonDisplayed() {
        return verifyIfExist(buttonOpenFaucet);
    }

    public Boolean isLoginButtonDisplayed() {
        return verifyIfExist(buttonOpenLogin);
    }

    public Boolean isWidgetPortfolioDisplayed() {
        return verifyIfExist(divWidgetPortfolio);
    }

    public Boolean isUserLoggedIn() {
        return verifyIfExist(buttonUserProfile);
    }

    // market ticket bar
    public Boolean isCoinSelectorDisplayed() {
        return verifyIfExist(buttonOpenPairSelector);
    }

    public Boolean isCoinNameDisplayed() {
        return verifyIfExist(spanTickerPairName);
    }

    // here can list and verify all market ticker bar component that consist of:
    // last price, price change, high price, low price, live indicator etc
    public Boolean isMarketTickerBarDisplayed() {
        return verifyIfExist(divTickerLastPrice);
    }

    public void selectCoin(String coinName) {
        click(buttonPairCoinSelector);
        getElement(divModalPairSelector);

        String coin = coinName.toUpperCase();
        inputText(coin, inputSearchPair);

        String[] coinPair = getCoinPair(coin);
        String pairId = (coinPair[0] + "_" + coinPair[1]).toLowerCase();

        if (!verifyIfExist(buttonPairItem, pairId)) {
            throw new IllegalArgumentException("Coin not found: " + coin);
        }

        click(buttonPairItem, pairId);

        if (verifyIfExist(divModalPairSelector)) {
            throw new IllegalArgumentException("Selector Modal is not closing: " + divModalPairSelector);
        }
    }

    public String[] getCoinPair(String coinName) {
        String coin = coinName.toUpperCase();

        String[] coinPair = coin.trim().toUpperCase().split("/");

        if (coinPair.length != 2) {
            throw new IllegalArgumentException("Coin not found: " + coin);
        }

        return coinPair;
    }

    public Boolean isOnBuyTab() {
        return getText(buttonSubmitOrder).toUpperCase().contains("BELI");
    }

    public void goToTradingTab(GlobalConstant.TRADING_ACTION action) {
        if (action.getAction().equals(GlobalConstant.TRADING_ACTION.BUY.getAction())) {
            click(buttonTabSideBuy);
        } else if (action.getAction().equals(GlobalConstant.TRADING_ACTION.SELL.getAction())) {
            click(buttonTabSideSell);
        }
    }

    public void tradeCoinByAmount(GlobalConstant.TRADING_ACTION action, int orderPrice, int orderAmount) {
        inputText(Integer.toString(orderPrice), inputOrderPrice);
        inputText(Integer.toString(orderAmount), inputOrderAmount);

        click(buttonSubmitOrder);
    }

    public Integer getLastPrice() {
        String lastPrice = getText(divTickerLastPrice);
        String cleanLastPrice = lastPrice.toUpperCase().replace("RP ", "").replace(".", "");

        try {
            return Integer.parseInt(cleanLastPrice);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format: " + cleanLastPrice);
        }
    }

    public boolean verifyOrderInOpenOrders(String coinPair, GlobalConstant.TRADING_ACTION action, int amount, int price) {
        click(buttonTabOpenOrders);
        return isOrderListed(coinPair, action, amount, formatRupiah((long) price));
    }

    public boolean verifyOrderInHistory(String coinPair, GlobalConstant.TRADING_ACTION action, int amount, int price) {
        click(buttonTabOrderHistory);
        return isOrderListed(coinPair, action, amount, formatRupiah((long) price));
    }

    private boolean isOrderListed(String coinPair, GlobalConstant.TRADING_ACTION action, int amount, String priceStr) {
        String coinPairStr = coinPair.trim().toUpperCase();                                    // BTC/IDR
        String actionStr = action.getAction().trim().toUpperCase();                                    // BUY
        String amountStr = new BigDecimal(amount).setScale(4, RoundingMode.HALF_UP)
                .toPlainString() + " " + coinPairStr.split("/")[0];                         // 0.0010 BTC

        if (!verifyIfExist(trOrderRows)) {                      // wait for the table
            log.info("Orders table is empty");
            return false;
        }

        for (WebElement row : getElements(trOrderRows)) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() < 6) continue;

            if (clean(cells.get(1).getText()).equals(coinPair)
                    && clean(cells.get(3).getText()).equals(actionStr)
                    && (priceStr == null || clean(cells.get(4).getText()).equals(priceStr))
                    && clean(cells.get(5).getText()).equals(amountStr)) {
                log.info("Order found: " + action + " - " + coinPair + " - " + amount + " - " + priceStr);
                return true;
            }
        }
        log.info("Order not listed: " + action + " - " + coinPair + " - " + amount + " - " + priceStr);
        return false;
    }

    public Boolean verifyOrderCreated(GlobalConstant.TRADING_ACTION action, int orderAmount, String coin) {
        String[] coinPair = getCoinPair(coin);
        if (!verifyIfExist(GlobalConstant.WAIT_DURATION.SHORT, toastNotification)) {
            log.info("no toast is displayed");
            return false;
        }

        String message = getText(toastMessage);
        log.info("This is the message: " + message);

        return message.contains(action.getAction().toUpperCase())
                && message.contains(new BigDecimal(orderAmount).stripTrailingZeros().toPlainString())
                && message.contains(coinPair[0].toUpperCase());
    }

    public boolean verifyOrderFailed(String expectedMessagePart) {
        if (!verifyIfExist(GlobalConstant.WAIT_DURATION.DEFAULT, toastNotification)) {
            log.info("[verifyOrderFailed] No toast displayed");
            return false;
        }

        String message = getText(toastMessage);
        boolean matches = message.contains(expectedMessagePart);

        if (!matches) {
            log.info("[verifyOrderFailed] Expected " +  expectedMessagePart + "  in toast, but was: " + message);
        }
        return matches;
    }

    public void dismissAllToasts() {
        for (int i = 0; i < 10 && verifyIfExist(buttonDismissToast); i++) {
            try {
                getElements(buttonDismissToast).getFirst().click();
            } catch (StaleElementReferenceException | IndexOutOfBoundsException ignored) {
            }
        }
    }


    public void tradeCoinByQuickPercentage(GlobalConstant.TRADING_ACTION action, int orderPrice, GlobalConstant.QUICK_PERCENTAGE quickPercentage) {

    }

    public void quickLogin(String email) {
        click(buttonOpenLogin);
        if (!verifyIfExist(divModalLogin)) {
            throw new IllegalStateException("Login modal is not opened");
        }

        click(buttonQuickAccount, email);
    }

    public String getCurrentCoinDisplayed() {
        return getText(spanTickerPairSymbol);
    }

    // trading chart component
    public Boolean isAllButtonTimeFrameDisplayed() {
        if (!verifyIfExist(buttonTimeframe, "1m")) {
            return false;
        } else if (!verifyIfExist(buttonTimeframe, "5m")) {
            return false;
        } else if (!verifyIfExist(buttonTimeframe, "15m")) {
            return false;
        } else if (!verifyIfExist(buttonTimeframe, "1h")) {
            return false;
        } else return verifyIfExist(buttonTimeframe, "1D");
    }

    // orders table component
    public Boolean isOrdersTableDisplayed() {
        return verifyIfExist(divOrdersTable);
    }

    private String clean(String text) {
        return text.trim().replaceAll("\\s+", " ");
    }

    private String formatRupiah(long price) {
        return "Rp " + String.format("%,d", price).replace(',', '.');
    }
}
