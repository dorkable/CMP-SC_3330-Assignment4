package edu.oop.guild.seal;

import java.util.Objects;

public class GlowStoneSeal implements PackageSeal{

	@Override
	public String apply(String name) {
		Objects.requireNonNull(name, "name of package must not be null");
		return ("◆ " + name + " ◆");
	}

	@Override
	public int durability() {
		return 12;
	}

}
