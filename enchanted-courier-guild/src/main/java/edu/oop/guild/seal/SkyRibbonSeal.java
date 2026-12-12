package edu.oop.guild.seal;

public class SkyRibbonSeal implements PackageSeal{

	@Override
	public String apply(String name) {
		if (name == null) {
			throw new NullPointerException();
		}
		return ("☁ " + name + " ☁");
	}

	@Override
	public int durability() {
		return 7;
	}

}
