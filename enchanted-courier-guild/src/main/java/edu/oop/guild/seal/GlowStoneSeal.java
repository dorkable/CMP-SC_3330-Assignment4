package edu.oop.guild.seal;

public class GlowStoneSeal implements PackageSeal{

	@Override
	public String apply(String name) {
		// TODO Auto-generated method stub
		return ("◆ " + name + " ◆");
	}

	@Override
	public int durability() {
		// TODO Auto-generated method stub
		return 12;
	}

}
