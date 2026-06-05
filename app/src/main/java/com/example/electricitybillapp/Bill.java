package com.example.electricitybillapp;

public class Bill {

    int id;
    String month;
    int unitUsed;
    int rebate;
    double totalCharges;
    double finalCost;

    public Bill(
            int id,
            String month,
            int unitUsed,
            int rebate,
            double totalCharges,
            double finalCost
    ) {

        this.id = id;
        this.month = month;
        this.unitUsed = unitUsed;
        this.rebate = rebate;
        this.totalCharges = totalCharges;
        this.finalCost = finalCost;

    }

    public int getId() {
        return id;
    }

    public String getMonth() {
        return month;
    }

    public int getUnitUsed() {
        return unitUsed;
    }

    public int getRebate() {
        return rebate;
    }

    public double getTotalCharges() {
        return totalCharges;
    }

    public double getFinalCost() {
        return finalCost;
    }
}