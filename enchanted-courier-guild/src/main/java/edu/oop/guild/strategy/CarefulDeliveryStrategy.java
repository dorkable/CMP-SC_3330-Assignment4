package edu.oop.guild.strategy;

import java.util.Objects;

import edu.oop.guild.model.DeliveryRequest;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
    private static final int COST_PER_KILOGRAM = 2;
    private static final int COST_PER_LEAGUE = 3;

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request cannot be null");

        int packageHandlingFee = switch (request.getPackageType()) {
            case FOOD -> 18;
            case POTION -> 23;
            case ARTIFACT -> 35;
        };

        return packageHandlingFee + request.getWeightKg() * COST_PER_KILOGRAM + request.getDistanceLeagues() * COST_PER_LEAGUE;
    }
}
