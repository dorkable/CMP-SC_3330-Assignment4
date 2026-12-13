package edu.oop.guild.strategy;

import java.util.Objects;

import edu.oop.guild.model.DeliveryRequest;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 25;
    private static final int COST_PER_KILOGRAM = 2;
    private static final int COST_PER_LEAGUE = 4;
    private static final int FRAGILE_HANDLING_FEE = 10;

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request cannot be null");

        int price = BASE_FEE + request.getWeightKg() * COST_PER_KILOGRAM + request.getDistanceLeagues() * COST_PER_LEAGUE;

        if (request.isFragile()) {
            price += FRAGILE_HANDLING_FEE;
        }

        return price;
    }
}
