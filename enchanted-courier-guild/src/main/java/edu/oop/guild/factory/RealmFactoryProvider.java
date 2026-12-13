package edu.oop.guild.factory;

import java.util.Objects;

import edu.oop.guild.model.RealmType;

public class RealmFactoryProvider {
    public RealmFactory forRealm(RealmType realmType) {
        Objects.requireNonNull(realmType, "realmType must not be null");
        switch (realmType) {
        
        	case SKY: 
        		return new SkyRealmFactory();
        	case UNDERGROUND: 
        		return new UndergroundRealmFactory();
        		
        	default: 
        		throw new IllegalStateException("Realm does not have registered Factory: " + realmType);	
        }
    }
}
