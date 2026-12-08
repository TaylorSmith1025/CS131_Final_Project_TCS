
public abstract class Companion {
	protected String name;
	protected String role;
	protected String weapon;
	protected Stats stats;

	public Companion(String name, String role, String weapon, Stats stats) {
		this.name = name;
		this.role = role;
		this.weapon = weapon;
		this.stats = stats;
	}
	
	//Polymorphic overridden by subclasses
	public abstract void performCombatAction();
	public abstract void applyPartyBonus(Stats playerStats);
	
	@Override
	public String toString() {
		return name + " (" + role + ")" + stats.toString();
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @return the role
	 */
	public String getRole() {
		return role;
	}
	
	/**
	 * @return the weapon
	 */
	public String getWeapon() {
		return weapon;
	}

	/**
	 * @return the stats
	 */
	public Stats getStats() {
		return stats;
	}
	
	
}
