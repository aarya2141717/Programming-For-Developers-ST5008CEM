package question4;

import java.util.*;

class EnergySource {
    String name;
    int capacity;
    double costPerUnit;
    boolean renewable;

    public EnergySource(String name, int capacity, double costPerUnit, boolean renewable) {
        this.name = name;
        this.capacity = capacity;
        this.costPerUnit = costPerUnit;
        this.renewable = renewable;
    }
}

public class SmartGridOptimizer {

    public static void main(String[] args) {

        // Define energy sources
        List<EnergySource> sources = new ArrayList<>();
        sources.add(new EnergySource("Solar", 50, 2.0, true));
        sources.add(new EnergySource("Hydro", 40, 3.0, true));
        sources.add(new EnergySource("Diesel", 100, 6.0, false));

        // District demand per hour
        Map<String, Integer> demand = new HashMap<>();
        demand.put("DistrictA", 60);
        demand.put("DistrictB", 30);

        allocateEnergy(sources, demand);
    }

    public static void allocateEnergy(List<EnergySource> sources, Map<String, Integer> demand) {

        // Sort sources by cost (Greedy strategy)
        sources.sort(Comparator.comparingDouble(s -> s.costPerUnit));

        double totalCost = 0;
        int renewableUsed = 0;
        int totalEnergyUsed = 0;

        System.out.println("----- Energy Allocation Report -----");

        for (String district : demand.keySet()) {

            int remaining = demand.get(district);

            System.out.println("\nDistrict: " + district);
            System.out.println("Demand: " + remaining);

            for (EnergySource source : sources) {

                if (remaining <= 0)
                    break;

                int energyUsed = Math.min(source.capacity, remaining);
                remaining -= energyUsed;

                double cost = energyUsed * source.costPerUnit;
                totalCost += cost;
                totalEnergyUsed += energyUsed;

                if (source.renewable)
                    renewableUsed += energyUsed;

                System.out.println("Used " + energyUsed + " from " + source.name +
                        " | Cost: " + cost);
            }

            if (remaining > 0) {
                System.out.println("WARNING: Demand not fully satisfied!");
            }
        }

        double renewablePercentage = (renewableUsed * 100.0) / totalEnergyUsed;

        System.out.println("\n----- Summary -----");
        System.out.println("Total Energy Used: " + totalEnergyUsed);
        System.out.println("Total Cost: " + totalCost);
        System.out.println("Renewable Energy %: " + renewablePercentage + "%");
    }
}

//Time Complexity:O(n log n) due to sorting the energy sources by cost.
