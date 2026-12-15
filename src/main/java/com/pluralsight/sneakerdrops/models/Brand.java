package com.pluralsight.sneakerdrops.models;

public class Brand {
    private int brandId;
    private String name;
    private Headquarters headquarter;

    public Brand() {
    }

    public Brand(int brandId, String name, Headquarters headquarter) {
        this.brandId = brandId;
        this.name = name;
        this.headquarter = headquarter;
    }

    public int getBrandId() {
        return brandId;
    }

    public void setBrandId(int brandId) {
        this.brandId = brandId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Headquarters getHeadquarter() {
        return headquarter;
    }

    public void setHeadquarter(Headquarters headquarter) {
        this.headquarter = headquarter;
    }
}
