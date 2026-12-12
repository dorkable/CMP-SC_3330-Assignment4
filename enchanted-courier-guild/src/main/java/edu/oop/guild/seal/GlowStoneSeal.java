package edu.oop.guild.seal;

public class GlowStoneSeal implements PackageSeal{

	@Override
	public String apply(String name) {
		if (name == null) {
			throw new NullPointerException();
		}
		// TODO Auto-generated method stub
		return ("◆ " + name + " ◆");
	}

	@Override
	public int durability() {
		// TODO Auto-generated method stub
		return 12;
	}

}
