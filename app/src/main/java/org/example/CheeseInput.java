package org.example;

import java.util.List;

public class CheeseInput {

    private static final int treatment_type = 9;
    private static final int organic = 6;
    private static final int moisture_percent = 3;
    private static final int type = 8;

    public String[] process(List<String> entry) {
        String[] output = new String[4];

        String moisture = entry.get(moisture_percent);
        try {
            output[0] = moisture;
            Double.parseDouble(moisture);
        } catch (NumberFormatException e) {
            output[0] = "Unlisted";
        }

        String isOrganic = entry.get(organic);
        if (isOrganic.equals("0") || isOrganic.equals("1")) {
            output[1] = isOrganic;
        } else {
            // brute force
            output[1] = findOrganic(entry);
        }

        String treatment = entry.get(treatment_type);
        if (treatment.equals("Pasteurized") || treatment.equals("Raw Milk") || treatment.equals("Thermised")) {
            output[2] = treatment;
        } else {
            // brute force
            output[2] = findTreatmentType(entry);
        }

        String milkType = entry.get(type);
        if (milkType.equals("Cow") || milkType.equals("Ewe") || milkType.equals("Goat") || milkType.equals("Buffalo")) {
            output[3] = milkType;
        } else {
            // brute force
            output[3] = findType(entry);
        }

        return output;
    }

    private String findOrganic(List<String> entry) {

        for (String s : entry) {

            switch (s) {
                case "0":
                    return "0";
                case " 1":
                    return "1";
            }
        }
        return "Unlisted";
    }

    private String findTreatmentType(List<String> entry) {
        for (String s : entry) {

            switch (s) {
                case "Pasteurized":
                    return "Pasteurized";
                case "Raw Milk":
                    return "Raw Milk";
                case "Thermised":
                    return "Thermised";
            }
        }

        return "Unlisted";
    }

    private String findType(List<String> entry) {

        for (String s : entry) {
            switch (s) {
                case "Cow":
                    return "Cow";
                case "Goat":
                    return "Goat";
                case "Ewe":
                    return "Ewe";
                case "Buffalo":
                    return "Buffalo";
            }
        }
        return "Unlisted";
    }

}
