package com.smallcase.useq.api.endpoints;

public class PlatformEndpoints {

    public static final String INITIATE_ONBOARDING = "/api/v1/use/onboarding/initiate";
    public static final String ONBOARDING_STATUS = "/api/v1/use/onboarding/status";
    public static final String PLACE_ORDER = "/api/v1/use/orders/place";
    public static final String ORDER_STATUS = "/api/v1/use/orders/{orderId}/status";
    public static final String ORDER_HISTORY = "/api/v1/use/orders/history";
    public static final String CANCEL_ORDER = "/api/v1/use/orders/{orderId}/cancel";
    public static final String PORTFOLIO = "/api/v1/use/portfolio";
    public static final String HOLDINGS = "/api/v1/use/portfolio/holdings";
    public static final String ADD_FUNDS = "/api/v1/use/remittance/outward";
    public static final String WITHDRAW_FUNDS = "/api/v1/use/remittance/inward";
    public static final String FX_QUOTE = "/api/v1/use/remittance/fx-quote";
    public static final String WALLET_BALANCE = "/api/v1/use/wallet/balance";
    public static final String MARKET_STATUS = "/api/v1/use/market/status";
    public static final String TRANSACTION_ID = "/api/v1/use/orders/transaction-id";
    public static final String BATCH_ORDER = "/api/v1/use/orders/batch";
    public static final String BATCH_ORDER_STATUS = "/api/v1/use/orders/batch/{batchId}/status";
    public static final String AUTH_SEND_OTP = "/api/v1/auth/otp/send";
    public static final String AUTH_VERIFY_OTP = "/api/v1/auth/otp/verify";
}
