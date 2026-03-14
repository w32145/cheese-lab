package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CheeseList {
    private ArrayList<Cheese> list = new ArrayList<Cheese>();

    public void add(Cheese cheese) {
        list.add(cheese);
    }

    public int[] PastAndRawCount() {
        int[] counts = new int[2];
        for (Cheese cheese : list) {
            String type = cheese.MilkTreatmentTypeEn;
            if (type.equals("Pasteurized")) {
                counts[0]++;
            }
            else if (type.equals("Raw Milk")) {
                counts[1]++;
            }
        }
        return counts;
    }

    public int OrganicOver41() {
        int count = 0;

        for (Cheese cheese : list) {
            
            String sMoisture = cheese.MoisturePercent;
            Double dMoisture = 0.0;

            if (!sMoisture.equals("Unlisted")) {
                dMoisture = Double.parseDouble(sMoisture);
            }
            else {
                continue;
            }
            
            if (cheese.Organic.equals("1") && dMoisture > 41.0) {
                count++;
            }
        }
        return count;
    }

    public String mostCommonType() {
    Map<String, Integer> counts = new HashMap<>();

    counts.put("Cow", 0);
    counts.put("Goat", 0);
    counts.put("Ewe", 0);
    counts.put("Buffalo", 0);

        for (Cheese cheese : list) {
            
 switch (cheese.MilkTypeEn) {
            case "Cow":
                counts.put("Cow", counts.get("Cow") + 1);
                break;
            case "Goat":
                counts.put("Goat", counts.get("Goat") + 1);
                break;
            case "Ewe":
                counts.put("Ewe", counts.get("Ewe") + 1);
                break;
            case "Buffalo":
                counts.put("Buffalo", counts.get("Buffalo") + 1);
                break;
        }

    }
    return max(counts);
}

private String max(Map<String, Integer> inputs) {
    int max = 0;
    String mostCommon = "";
    for (Map.Entry<String, Integer> entry : inputs.entrySet())  {
        int value = entry.getValue();
    if (value > max) {
        max = value;
        mostCommon = entry.getKey();
    }
}
return mostCommon;
}
}
