package org.example;

public class Cheese {
    public String MilkTreatmentTypeEn;
    public String Organic;
    public String MoisturePercent;
    public String MilkTypeEn;

    public Cheese (String[] inputs) {
        MoisturePercent = inputs[0];
        Organic = inputs[1];
        MilkTreatmentTypeEn = inputs[2];
        MilkTypeEn = inputs[3];
    }
}
