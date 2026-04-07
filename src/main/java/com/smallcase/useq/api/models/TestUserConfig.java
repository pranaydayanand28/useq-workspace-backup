package com.smallcase.useq.api.models;

import lombok.Data;

import java.util.Map;

@Data
public class TestUserConfig {
    private Map<String, TestUser> users;
}
