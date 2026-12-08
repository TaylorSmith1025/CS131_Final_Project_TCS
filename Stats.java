/**
 * 
 */
import java.util.Scanner;
/**
 * 
 */
public class Stats{
	private int Str;
	private int Wis;
	private int Ag;
	private int Dex;
	
	/**Overloaded constructor for Companions & Enemies**/
	public Stats(int Str, int Wis, int Ag, int Dex) {
		this.Str = Str;
		this.Wis = Wis;
		this.Ag = Ag;
		this.Dex = Dex;
	}
	
	public Stats(Scanner scanner) {
		this.Str = 3;
		this.Wis = 3;
		this.Ag = 3;
		this.Dex = 3;
		int totalPoints = 10;
		
		System.out.println("\n--- Character Creation ---");
		System.out.println("All stats start at a base of 3.");
		System.out.println("You have " + totalPoints + " extra points to distribute.");
		
		
		/**Distribute Strength**/
		int strAdded = allocateStat(scanner, "Strength", this.Str, totalPoints);
		this.Str += strAdded;
		totalPoints -= strAdded;
		
		/**Distributes Wisdom**/
		int wisAdded = allocateStat(scanner, "Wisdom", this.Wis, totalPoints);
		this.Wis += wisAdded;
		totalPoints -= wisAdded;
			
		
		/**Distribute Agility **/
		int AgAdded = allocateStat(scanner, "Agility", this.Ag, totalPoints);
		this.Ag += AgAdded;
		totalPoints -= AgAdded;
		
		/**Automatically Distribute remaining points to Dexterity**/
		this.Dex += totalPoints;
		System.out.println("\nDexterity (current 3:) | Remaining points automatically allocated: +" + totalPoints);
		System.out.println("Final Dexterity: " + this.Dex);
		
		/**Clears the leftover character from scanner.nextInt()**/
		scanner.nextLine();
	}
	
	private int allocateStat(Scanner scanner, String statName, int currentVal, int remainingPoints) {
		if (remainingPoints == 0) {
			System.out.println(statName + " (current: " + currentVal + ") | 0 remaining.");
			return 0;
		}
		while (true) {
			System.out.println(statName + " (current: " + currentVal + ") | Points remaining: " + remainingPoints);
			System.out.print("Enter points to add to " + statName + ": ");
			
			if (scanner.hasNextInt()) {
				int input = scanner.nextInt();
				if(input >= 0 && input <= remainingPoints) {
					System.out.println(statName + ": " + (currentVal + input) + "\n");
					return input;
				}
			}
			else {
				scanner.next();/**Clears invalid non-integers**/
			}
			System.out.println("Invalid input! Enter a value between 0 and " + remainingPoints + ".\n");
		}
	}

	@Override
	public String toString() {
		return String.format("STR: %d (+%d) | WIS: %d (+%d) | AG: %d (+%d) | DEX: %d (+%d)",
				Str, getBonus(Str), Wis, getBonus(Wis), Ag, getBonus(Ag), Dex, getBonus(Dex));
	}
	
	public int getBonus(int statValue) {
		// TODO Auto-generated method stub
		return statValue / 2;
	}

	public int getStr() {
		return Str;
	}

	public void setStr(int str) {
		Str = str;
	}

	public int getWis() {
		return Wis;
	}

	public void setWis(int wis) {
		Wis = wis;
	}

	public int getAg() {
		return Ag;
	}

	public void setAg(int ag) {
		Ag = ag;
	}

	public int getDex() {
		return Dex;
	}

	public void setDex(int dex) {
		Dex = dex;
	}
	
}
