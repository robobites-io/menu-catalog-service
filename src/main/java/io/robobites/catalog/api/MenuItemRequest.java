package io.robobites.catalog.api;

public class MenuItemRequest {
    private String tenantId;
    private String kitchenId;
    private String name;
    private String category;
    private int basePriceCents;
    private boolean active;
    private boolean approved;
    private String ownerTeam;
    private Integer internalMarginBps;

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getKitchenId() {
        return kitchenId;
    }

    public void setKitchenId(String kitchenId) {
        this.kitchenId = kitchenId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getBasePriceCents() {
        return basePriceCents;
    }

    public void setBasePriceCents(int basePriceCents) {
        this.basePriceCents = basePriceCents;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public String getOwnerTeam() {
        return ownerTeam;
    }

    public void setOwnerTeam(String ownerTeam) {
        this.ownerTeam = ownerTeam;
    }

    public Integer getInternalMarginBps() {
        return internalMarginBps;
    }

    public void setInternalMarginBps(Integer internalMarginBps) {
        this.internalMarginBps = internalMarginBps;
    }
}
