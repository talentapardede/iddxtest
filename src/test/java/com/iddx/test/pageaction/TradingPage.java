package com.iddx.test.pageobject;

import com.iddx.BasePage;
import com.iddx.utils.FindByDynamic;
import lombok.Getter;

@Getter
public class TradingPageObject extends BasePage {
    @FindByDynamic(xpath = "//*[@data-testid='nvbar-logo-title']")
    private String textPageTitle;

    @FindByDynamic(xpath = "//*[@data-testid='btn-open-pair-selector']")
    private String buttonCoinSelector;

    @FindByDynamic(xpath = "//*[@data-testid='btn-submit-order']")
    private String buttonSubmitOrder;

    @FindByDynamic(xpath = "//*[@data-testid='indicator-live-feed']")
    protected String divIndicatorLiveFeed;
}
