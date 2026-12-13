package edu.oop.guild.model;
import edu.oop.guild.creature.*;

public class DeliveryPlan {
    private final DeliveryRequest request;
    private final Creature courier;
    private final String sealedLabel;
    private final int priceInCoins;
		    
	public DeliveryPlan(DeliveryRequest request, Creature courier, String sealedLabel, int priceInCoins){
		if(request == null)
			throw new NullPointerException("request cannot be null");
		if(courier == null)
			throw new NullPointerException("courier cannot be null");
		if(sealedLabel == null)
			throw new NullPointerException("sealedLabel cannot be null");
		if(priceInCoins < 0)
			throw new IllegalArgumentException("priceInCoins cannot be negative");
		
		this.request = request;
		this.courier = courier;
		this.sealedLabel = sealedLabel;
		this.priceInCoins = priceInCoins;
	}
	
	public DeliveryRequest getRequest(){
		return request;
	}
	
	public Creature getCourier(){
		return courier;
	}
	
	public String getSealedLabel(){
		return sealedLabel;
	}
	
	public int getPriceInCoins(){
		return priceInCoins;
	}
	
	public String summary(){
		String text = courier.name() + " delivers " + sealedLabel + " for " + priceInCoins + " coins";
		return text;
	}
}
