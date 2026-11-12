class WaterPokemon extends Pokemon {
	public WaterPokemon(String name, int hp, int attack, int level) {
		super(name, "Water", hp, attack, level);
	}
	@Override
	public void specialAttack() {
		System.out.println(name + " uses Water Pulse!");
	}
	@Override
	public void attack(Pokemon target) {
		if (isAsleep && !checkWakeup()) {
			System.out.println(name + " is sleeping and cannot attack...");
			return;
		}
		if (target.getType().equals("Fire")) {
			System.out.println("It is at adavantage against Fire type");
			int damage = (this.attack * 2) + (int)(Math.random() * 20);
			target.takeDamage(damage);
			System.out.println(name + " attacks " + target.getName() + " for " + damage + " damage!");
		} else {
			super.attack(target);
		}
	}
	protected boolean checkWakeup() {
		if (isAsleep && (System.currentTimeMillis() - sleepStartTime) > 5000) {
			isAsleep = false;
			hp = maxHp;
			System.out.println(name + " woke up and is fully healed :D");
		}
		return !isAsleep;
	}
}