package edu.oop.guild.seal;

public class SkyRibbonSeal implements PackageSeal{

	@Override
	public String apply(String name) {
		return ("☁ " + name + " ☁");
	}

	@Override
	public int durability() {
		return 7;
	}

}
