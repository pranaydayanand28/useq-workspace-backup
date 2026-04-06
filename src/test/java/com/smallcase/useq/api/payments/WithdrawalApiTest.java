package com.smallcase.useq.api.payments;

import com.smallcase.useq.api.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

@Feature("Withdrawal API")
public class WithdrawalApiTest extends BaseApiTest {

    @Test(groups = {"api", "payments", "withdraw", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify inward remittance initiation returns valid response")
    public void testInitiateWithdrawal() {
        // TODO: Call withdrawal API with valid amount, verify 200 and response body
    }

    @Test(groups = {"api", "payments", "withdraw", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify withdrawal rejected when amount exceeds available balance")
    public void testWithdrawalExceedsBalance() {
        // TODO: Call withdrawal API with amount > wallet balance, verify rejection
    }

    @Test(groups = {"api", "payments", "withdraw", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify withdrawal rejected below minimum withdrawal amount")
    public void testWithdrawalBelowMinimum() {
        // TODO: Call withdrawal API with amount below minimum, verify rejection
    }
}
