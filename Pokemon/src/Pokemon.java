abstract class Pokemon {
    protected String name;
    protected String type;
    protected int hp;
    protected int maxHp;
    protected int attack;
    protected int level;
    protected boolean isAsleep;
    protected long sleepStartTime;
    
    public Pokemon(String name, String type, int hp, int attack, int level) {
    	this.name = name;
    	this.type = type;
    	this.hp = hp;
    	this.maxHp = hp;
    	this.attack = attack;
    	this.level = level;
    	this.isAsleep = false;
    }
    public abstract void specialAttack();
    
    public void attack(Pokemon target) {
    	if (isAsleep && !checkWakeup()) {
    		System.out.println(name + " is sleeping and cannot attack...");
    		return;
    	}
    	int damage = this.attack + (int)(Math.random() * 20);
    	target.takeDamage(damage);
    	System.out.println(name + " attacks " + target.getName() + " for " + damage + " damage!");
    }
    public void takeDamage(int damage) {
    	this.hp = Math.max(0, this.hp - damage);
    }
    public void setCurrentHp(int hp) {
    	this.hp = Math.max(0, Math.min(hp, maxHp));
    }
    public void heal() {
    	this.isAsleep = true;
    	this.sleepStartTime = System.currentTimeMillis();
    	System.out.println(name + " is now sleeping and healing...");
    }
    protected boolean checkWakeup() {
    	if (isAsleep && (System.currentTimeMillis() - sleepStartTime) > 5000) {
    		isAsleep = false;
    		hp = maxHp;
    		System.out.println(name + " woke up and is fully healed!");
    		return true;
    	}
    	return !isAsleep;
    }
    public void updateSleepStatus() {
    	checkWakeup();
    }
    public boolean isAlive() {
    	return hp > 0;
    }
    
    //getters
    public String getName() { return name; }
    public String getType() {return type; }
    public int getHp() {return hp; }
    public int getMaxHp() {return maxHp; }
    public int getAttack() {return attack; }
    public int getLevel() {return level; }
    public boolean isAsleep() {
    	checkWakeup();
    	return isAsleep;
    }
    
    @Override
    public String toString() {
    	checkWakeup();
    	String status = isAsleep ? " (Sleeping)" : "";
    	return name + " (Level " + level + ") - HP: " + hp + "/" + maxHp + status;
    }
}