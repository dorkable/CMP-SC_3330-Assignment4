package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class StandardDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 3;
    private static final int COST_PER_KILOGRAM = 2;
    private static final int COST_PER_LEAGUE = 3;
    private static final int FRAGILE_HANDLING_FEE = 5;

    @Override
    public int estimateCoins(DeliveryRequest request) {
    	if(request == null)
			throw new NullPointerException("request cannot be null");

        int price = BASE_FEE + request.getWeightKg() * COST_PER_KILOGRAM + request.getDistanceLeagues() * COST_PER_LEAGUE;

        if (request.isFragile()) {
            price += FRAGILE_HANDLING_FEE;
        }

        return price;
    }
}
