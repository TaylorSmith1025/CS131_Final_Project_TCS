
public class Warrior extends Companion{
	public Warrior(String name) {
		super(name, "Warrior", "Iron Broadsword", new Stats(7, 3,  4, 4));
	}
	
	@Override
	public void performCombatAction() {
		System.out.println(name + " charges forward and swings their " + weapon + "!");
	}
	
	@Override
	public void applyPartyBonus(Stats playerStats) {
		playerStats.setStr(playerStats.getStr() + 1);
		System.out.println(name + "'s combat expertist grants you +1 Strength!");
	}
}
