class FirePokemon extends Pokemon {
	public FirePokemon(String name, int hp, int attack, int level) {
		super(name, "Fire", hp, attack, level);
	}
	
	@Override
	public void specialAttack() {
		System.out.println(name + " uses flame burst!");
	}
	
	@Override
	public void attack(Pokemon target) {
		if (isAsleep && !checkWakeup()) {
			System.out.println(name + " is sleeping and cannot battle...");
			return;
		}
		if (target.getType().equals("Grass")) {
			System.out.println("It is at adavantage against Grass type");
			int damage = (this.attack * 2) + (int)(Math.random() * 20);
			target.takeDamage(damage);
			System.out.println(name + " attacks " + target.getName() + " for " + damage + "damage!");
		} else {
			super.attack(target);
		}
	}
	
	private boolean checkWakeUp() {
		if (isAsleep && (System.currentTimeMillis() - sleepStartTime) > 5000) {
			isAsleep = false;
			hp = maxHp;
			System.out.println(name + " woke up and is fully healed :D");
			return true;
		}
		return !isAsleep;
	}
}