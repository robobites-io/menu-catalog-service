package io.robobites.catalog.domain;

import java.io.Serializable;
import java.math.BigDecimal;

public class PricingRule implements Serializable {
    private String region;
    private String category;
    private BigDecimal multiplier;

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getMultiplier() {
        return multiplier;
    }

    public void setMultiplier(BigDecimal multiplier) {
        this.multiplier = multiplier;
    }
}
