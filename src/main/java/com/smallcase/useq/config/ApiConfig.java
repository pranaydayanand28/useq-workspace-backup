package com.smallcase.useq.config;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class ApiConfig {

    public static RequestSpecification platformSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(EnvConfig.getInstance().getPlatformApiUrl())
                .setContentType(ContentType.JSON)
                .addFilter(new LogFilter())
                .build();
    }

    public static RequestSpecification ttSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(EnvConfig.getInstance().getTtApiUrl())
                .setContentType(ContentType.JSON)
                .addFilter(new LogFilter())
                .build();
    }
}
