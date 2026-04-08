package com.smallcase.useq.api.clients;

import com.smallcase.useq.api.endpoints.PlatformEndpoints;
import com.smallcase.useq.config.ApiConfig;
import com.smallcase.useq.config.EnvConfig;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthApiClient {

    public Response sendOtp(String phone) {
        return given()
                .spec(ApiConfig.platformSpec())
                .body("{\"phone\": \"" + phone + "\"}")
                .post(PlatformEndpoints.AUTH_SEND_OTP);
    }

    public Response verifyOtp(String phone, String otp) {
        return given()
                .spec(ApiConfig.platformSpec())
                .body("{\"phone\": \"" + phone + "\", \"otp\": \"" + otp + "\"}")
                .post(PlatformEndpoints.AUTH_VERIFY_OTP);
    }

    public String getAuthToken(String phone) {
        String otp = EnvConfig.getInstance().getTestOtp();
        sendOtp(phone);
        Response res = verifyOtp(phone, otp);
        if (res.statusCode() != 200) {
            throw new RuntimeException("Login failed for phone: " + phone + ", status: " + res.statusCode());
        }
        return res.jsonPath().getString("token");
    }
}
