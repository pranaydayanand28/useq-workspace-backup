package com.smallcase.useq.api;

import com.smallcase.useq.api.clients.AuthApiClient;
import com.smallcase.useq.api.clients.PlatformApiClient;
import com.smallcase.useq.api.models.TestUser;
import com.smallcase.useq.api.models.TestUserConfig;
import com.smallcase.useq.utils.TestDataManager;
import org.testng.annotations.BeforeClass;

public abstract class BaseApiTest {

    protected PlatformApiClient apiClient;
    private static TestUserConfig userConfig;
    private static final AuthApiClient authClient = new AuthApiClient();

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        initApiClientForUser("U-01");
    }

    protected void initApiClientForUser(String userId) {
        TestUser user = getTestUser(userId);
        String token = authClient.getAuthToken(user.getPhone());
        apiClient = new PlatformApiClient(token);
    }

    protected TestUser getTestUser(String userId) {
        if (userConfig == null) {
            userConfig = TestDataManager.loadTestData("users/test_users.json", TestUserConfig.class);
        }
        TestUser user = userConfig.getUsers().get(userId);
        if (user == null) {
            throw new IllegalArgumentException("Test user not found: " + userId);
        }
        return user;
    }
}
