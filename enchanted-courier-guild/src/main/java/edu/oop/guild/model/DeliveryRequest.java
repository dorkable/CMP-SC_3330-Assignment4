package edu.oop.guild.model;

public class DeliveryRequest {
	private PackageType packageType;
	private int weightKg;
	private int distanceLeagues;
	private RealmType destinationRealm;
	private boolean fragile;
	
	public DeliveryRequest(PackageType packageType, int weightKg, int distanceLeagues, RealmType destinationRealm, boolean fragile){
		//TODO: Recheck the constraints against the tests
		if(packageType.equals(null))
			throw new NullPointerException("packageType cannot be null");
		if(weightKg <= 0)
			throw new IllegalArgumentException("weightKg must be greater than 0");
		if(distanceLeagues <= 0)
			throw new IllegalArgumentException("distanceLeagues must be greater than 0");
		if(destinationRealm.equals(null))
			throw new NullPointerException("destinationRealm cannot be null");
		
		this.packageType = packageType;
		this.weightKg = weightKg;
		this.distanceLeagues = distanceLeagues;
		this.destinationRealm = destinationRealm;
		this.fragile = fragile;
	}
	
	public PackageType getPackageType(){
		return packageType;
	}
	
	public int getWeightKg(){
		return weightKg;
	}
	
	public int getDistanceLeagues(){
		return distanceLeagues;
	}
	
	public RealmType getDestinationRealm(){
		return destinationRealm;
	}
	
	public boolean isFragile(){
		return fragile;
	}

}
