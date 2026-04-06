package com.smallcase.useq.api;

import com.smallcase.useq.api.clients.PlatformApiClient;
import com.smallcase.useq.config.EnvConfig;
import org.testng.annotations.BeforeClass;

public abstract class BaseApiTest {

    protected PlatformApiClient apiClient;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        // TODO: Obtain auth token from test user login
        String authToken = System.getProperty("auth.token", "test-token");
        apiClient = new PlatformApiClient(authToken);
    }
}
