
public class Mage extends Companion {
	public Mage(String name) {
		super(name, "Mage", "Enchanted Staff", new Stats(2, 9, 3, 4));
	}
	
	@Override
	public void performCombatAction() {
		System.out.println(name + " raises their " + weapon + " and casts a fireball!");
	}
	
	@Override
	public void applyPartyBonus(Stats playerStats) {
		playerStats.setWis(playerStats.getWis() + 1);
		System.out.println(name + "'s arcane focus grants you +1 Wisdom!");
	}
}
