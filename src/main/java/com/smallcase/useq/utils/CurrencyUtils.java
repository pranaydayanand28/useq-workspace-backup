package com.smallcase.useq.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CurrencyUtils {

    public static BigDecimal convertInrToUsd(BigDecimal inrAmount, BigDecimal fxRate) {
        return inrAmount.divide(fxRate, 2, RoundingMode.HALF_UP);
    }

    public static BigDecimal convertUsdToInr(BigDecimal usdAmount, BigDecimal fxRate) {
        return usdAmount.multiply(fxRate).setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateTcs(BigDecimal totalRemittance, BigDecimal threshold) {
        if (totalRemittance.compareTo(threshold) <= 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal taxableAmount = totalRemittance.subtract(threshold);
        return taxableAmount.multiply(new BigDecimal("0.20")).setScale(2, RoundingMode.HALF_UP);
    }
}
