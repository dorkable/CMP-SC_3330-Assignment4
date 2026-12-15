
package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.*;
import edu.oop.guild.strategy.DeliveryCostStrategy;
import edu.oop.guild.seal.PackageSeal;

public class DeliveryPlanner {
    private final RealmFactory factory;
    private final DeliveryCostStrategy strategy;
    private final GuildLog log;

    public DeliveryPlanner(RealmFactory factory, DeliveryCostStrategy strategy, GuildLog log) {
    	if(factory == null)
			throw new NullPointerException("factory cannot be null");
        if(strategy == null)
			throw new NullPointerException("strategy cannot be null");
        if(log == null)
			throw new NullPointerException("log cannot be null");
        
    	this.factory = factory;
        this.strategy = strategy;
        this.log = log;
    }

    public DeliveryPlan plan(DeliveryRequest request) {
    	if(request == null)
			throw new NullPointerException("request cannot be null");

        Creature courier = factory.createCourier();

        if (!courier.canCarry(request)) {
            throw new IllegalStateException("Courier cannot carry this package to the destination");
        }

        int price = strategy.estimateCoins(request);

        String label = request.getPackageType().label() + " to " + request.getDestinationRealm().displayName();

        PackageSeal seal = factory.createSeal();
        String sealedLabel = seal.apply(label);

        DeliveryPlan deliveryPlan = new DeliveryPlan(request, courier, sealedLabel, price);

        log.record(deliveryPlan.summary());

        return deliveryPlan;
    }
}
