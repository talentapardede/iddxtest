package com.iddx.constant;

public class GlobalConstant {
    public static final String MAIN_DASHBOARD = "https://trading-simulator-qa-test.netlify.app/";
    public static final Integer TIMEOUT = 1000; // in millisecond

    // wait duration in millisecond
    public enum WAIT_DURATION {
        DEFAULT(TIMEOUT),
        LONG(5000),
        SHORT(3000);

        private final int timeout;

        WAIT_DURATION(int timeout) {
            this.timeout = timeout;
        }

        public int getTimeout() {
            return timeout;
        }
    }

    public enum TRADING_ACTION {
        BUY("BUY"),
        SELL("SELL");

        private final String action;

        TRADING_ACTION(String action) {
            this.action = action;
        }

        public String getAction() {
            return action;
        }
    }

    public enum QUICK_PERCENTAGE {
        PERCENT_25(25),
        PERCENT_50(50),
        PERCENT_75(75),
        PERCENT_100(100);

        private final int percentage;

        QUICK_PERCENTAGE(int percentage) {
            this.percentage = percentage;
        }

        public int getPercentage() {
            return percentage;
        }
    }
}
