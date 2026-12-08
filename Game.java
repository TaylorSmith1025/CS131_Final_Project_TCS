
/**
 * 
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
/**
 * 
 */
public class Game {
	private Stats playerStats;
	private Location currentlocation;
	private Weather currentWeather;
	private TeamManager<Companion> party;
	private int questStage = 1;

	public void start() {
		Scanner scanner = new Scanner(System.in);
		Random rand = new Random();

		System.out.println("Welcome to Dragon Hunter's Adventure​!");
		System.out.print("Enter your character's name: ");
		String name = scanner.nextLine();

		playerStats = new Stats(scanner);

		System.out.println("\n--- Character Summary ---");
		System.out.println("Name: " + name);
		System.out.println(playerStats);/** Calls playerStats.toString() **/	
		
		//Story Prologue//
		System.out.println("\n======================");
		System.out.println(" The Shadow Over Midna  ");
		System.out.println("=======================");
		System.out.println("For generations, the realm of Midna lived in peace.");
		System.out.println("That changed when the Ancient Dragon, Dracollo emerged");
		System.out.println("beneath the Crystal Cavern, darkening the skies.");
		System.out.println("\nArmed with nothing more but your wits, you arrive in Town, " + name + ".");
		System.out.println("Recruit allies, brave the wilds, and defeat the dragon before");
		System.out.println("the realm falls into chaos!");
		System.out.println("==========================\n");

		ArrayList<Location> locations = Location.createWorld();
		currentlocation = locations.get(0); /** Starts at Town **/
		party = new TeamManager<>();

		currentlocation.enterLocation();

		boolean isRunning = true;
		while (isRunning) {
			System.out.println("\n--- Action Menu ---");
			System.out.println("1. Travel to another location");
			System.out.println("2. Recruit a companion");
			System.out.println("3. View party, weather & stats");
			System.out.println("4. Fight an enemy");
			System.out.println("5. Quit");
			System.out.print("Choose an option: ");

			if (!scanner.hasNextInt()) {
				scanner.next();
				System.out.println("Invalid input. Please enter a number from 1-5");
				continue;
			}

			int choice = scanner.nextInt();
			scanner.nextLine();
			/** removes leftover lines **/

			switch (choice) {
			case 1:
				System.out.println("\nWhere would you like to travel?");
				List<Location> travelOptions = new ArrayList<>(currentlocation.getConnectedLocations());
				if(currentlocation.getSubArea() != null) {
					travelOptions.add(currentlocation.getSubArea());
				}
				for (int i = 0; i < travelOptions.size(); i++) {
					System.out.println((i + 1) + "." + travelOptions.get(i));
				}
				System.out.println("Enter location number: ");

				if (!scanner.hasNextInt()) {
					scanner.next();
					System.out.println("Invalid location.");
					break;
				}
				int locIndex = scanner.nextInt() - 1;
				scanner.nextLine();

				if (locIndex >= 0 && locIndex < travelOptions.size()) {
					currentlocation = travelOptions.get(locIndex);

					currentWeather = Weather.rollWeather();
					System.out.println("\nWeather: " + currentWeather.getLabel());
					System.out.println(currentWeather.getEffectDescription());

					int rawRoll = rand.nextInt(20) + 1;
					int modifier = currentWeather.getModifier();
					int totalRoll = rawRoll + modifier;
					System.out.printf("Travel Check: Rolled %d (%+d weather) = %d%n", rawRoll, modifier, totalRoll);

					Events travelEvent;
					if (totalRoll >= 11) {
						travelEvent = new PositiveEvent("Traveler's Blessing", "You found a hidden shrine", 1);
					} else {
						travelEvent = new NegativeEvent("Ambush", "Monsters strike from the shadows on your journey!",
								2);
					}
					travelEvent.triggerEvent(playerStats, party);
					currentlocation.enterLocation();
					displayStoryUpdate(currentlocation.getName(), questStage);
					questStage++;
					if(party.size() < 3 && rand.nextInt(100) < 25) {
						System.out.println("\nA wandering adventurer crosses path with you and offers to join you!");
						System.out.println("Recruit (1) Warrior, (2) Mage, or (0) Decline? ");
						
						if(scanner.hasNextInt()) {
							int recruitChoice = scanner.nextInt();
							scanner.nextLine();
							
							if(recruitChoice == 1 || recruitChoice == 2) {
								System.out.print("Enter companion's name: ");
								String compName = scanner.nextLine();
								Companion newComp = (recruitChoice == 1) ? new Warrior(compName) : new Mage(compName);
								
								if(party.add(newComp)) {
									System.out.println(newComp.getName() + " joined your party!");
									newComp.applyPartyBonus(playerStats);
								}
								else {
									System.out.println("You wish the traveler safe journeys and continue on.");
								}
									scanner.nextLine();
							}
						}
					}
				} else {
					System.out.println("Invalid location.");
					break;
				}
			break;

			case 2:
				if (party.isFull()) {
					System.out.println("Your party is already full!");
					break;
				}
				System.out.print("Recruit (1) Warrior or (2) Mage?");
				if (!scanner.hasNextInt()) {
					scanner.next();
					System.out.println("Invalid choice.");
					break;
				}

				int classChoice = scanner.nextInt();
				scanner.nextLine();

				System.out.print("Enter companion's name: ");
				String compName = scanner.nextLine();

				Companion newCompanion = null;
				if (classChoice == 1) {
					newCompanion = new Warrior(compName);
				} else if (classChoice == 2) {
					newCompanion = new Mage(compName);
				}

				else {
					System.out.println("Invalid choice.");
					break;
				}
				if (party.add(newCompanion)) {
					System.out.println(newCompanion.getName() + " joined your party!");
					newCompanion.applyPartyBonus(playerStats);
					break;
				}
			case 3:
				System.out.println("\n--- Current Weather ---");
				if (currentWeather != null) {
					System.out.println(currentWeather.getLabel() + " (" + currentWeather.getEffectDescription() + " )");
				} else {
					System.out.println("Clear / None");
				}
				System.out.println("\n---" + name + "'s Stats ---");
				System.out.println(playerStats);

				System.out.println("\n--- Party (" + party.size() + " /3) ---");
				if (party.size() == 0) {
					System.out.println("No companions recruited yet.");
				} else {
					for (int i = 0; i < party.size(); i++) {
						System.out.println((i + 1) + "." + party.get(i));
					}
				}
				break;
			case 4:
				if(startCombat(scanner, rand, name)) {
					isRunning = false;
				}
				break;
			case 5:
				System.out.println("Thanks for playing, " + name + "!");
				isRunning = false;
				break;

			default:
				System.out.println("Invalid option. Please choose 1 - 5.");
			}
		}
		scanner.close();
	}
	
	public void displayStoryUpdate(String locationName, int questStage) {
		System.out.println("\n-- Journal Update (Chapter " + questStage + ") ---");
		switch (locationName) {
		case "Town":
			System.out.println("The Town bustles with nervous merchants. Pedestrians whisper of");
			System.out.println("monsters spilling out of the Forest to the east.");
			break;
		case "Forest":
			System.out.println("Ancient oaks tower overhead. You spot deep claw marks");
			System.out.println("carved into the bark-something massive passed through towards the Mountain.");
			break;
		case "Mountain":
			System.out.println("Bitter winds howl across the rocky cliffs. From the summit,");
			System.out.println("you see smoke rising from the entrance of the Cave.");
		case "Cave":
			System.out.println("The cavern walls shimmer with crystals, reflecting a fiery glow");
			System.out.println("from deeper within. The Ancient Dragon's roar shakes the stone walls!");
			break;
		default:
			System.out.println("You press onward into the unknown...");
			break;
		}
	}

	private boolean startCombat(Scanner scanner, Random rand, String playerName) {
		String[] enemies = {"Wolf", "Forest Golem", "Troll", "Goblin"};
		String enemyName = enemies[rand.nextInt(enemies.length)];
		
		if(currentlocation != null && currentlocation.getName().equals("Crystal Cavern")) {
			enemyName = "Ancient Dragon";
			System.out.println("\n[BOSS] The ground trumbles as the Ancient Dragon awakens!");
		}
		else {
			enemyName = enemies[rand.nextInt(enemies.length)];
		}
		
		int playerHp = 100 + playerStats.getStr();
		int enemyHp = switch (enemyName) {
		case "Ancient Dragon" -> 500;
		case "Troll" -> 350;
		case "Forest Golem" -> 210;
		case "Wolf" -> 135;
		case "Goblin" -> 115;
		default -> 100; /** Fallback for new enemies added **/
		};
		
		/**Handles weather modifier in case weather is null**/
		int weatherMod = (currentWeather != null) ? currentWeather.getModifier() : 0;
		String weatherLabel = (currentWeather != null) ? currentWeather.getLabel() : "Clear";
		
		System.out.println("\n=== Combat Started: " + playerName + " Vs. " + enemyName + " ===");
		System.out.println("Active Weather: " + weatherLabel + "(Modifier: " + weatherMod + ")");
		
		while (playerHp > 0 && enemyHp > 0) {
			System.out.println("\n" + playerName + " HP: " + playerHp + " | " + enemyName + " HP: " + enemyHp);
			System.out.println("1. Attack (Strength)");
			System.out.println("2. Cast Spell (Wisdom)");
			System.out.println("3. Flee (Agility)");
			System.out.print("Choose your action: ");
		
			int action = 1;
			if (scanner.hasNextInt()) {
				action = scanner.nextInt();
			}
			else {
				scanner.next(); //Clear invalid inputs
			}
		
			// --- Player Turn ---
			int d20 = rand.nextInt(20) + 1;
			if (action == 1) {
				int attackRoll = d20 + playerStats.getBonus(playerStats.getStr()) + weatherMod;
				System.out.println("Tou rolled a " + d20 + " (Total with Str & Weather: " + attackRoll + ")");
				
				if(attackRoll >= 10) {
					int dmg = Math.max(1, playerStats.getStr() * 3) + rand.nextInt(15) + 10;
		 			enemyHp -= dmg;
					System.out.println("You hit the " + enemyName + " for " + dmg + " damage.");
				}
				else {
					System.out.println("Your attack missed!");
				}
			}
				
				else if(action == 2) {
					int spellRoll = d20 + playerStats.getBonus(playerStats.getWis()) + weatherMod;
					System.out.println("You rolled a " + d20 + " (Total with Wis & Weather: " + spellRoll + ")");
					if(spellRoll >= 10) {
						int dmg = (playerStats.getWis() * 3) + rand.nextInt(20) + 12;
						enemyHp -= dmg;
						System.out.println("You hit the " + enemyName + " for " + dmg + " damage.");
					}
					else {
						System.out.println("Your spell missed!");
					}
				}
					
					else if(action == 3) {
						int fleeRoll = d20 + playerStats.getBonus(playerStats.getAg());
						if(fleeRoll >= 12) {
							System.out.println("You rolled " + fleeRoll + " and successfully escaped!");
							return false;
						}
						else {
							System.out.println("You rolled " + fleeRoll + " and was blocked by the " + enemyName + "!");
						}
					}
						if (enemyHp > 0 && party.size() > 0) {
							System.out.println(" Companions' Turn ");
							for(int i = 0; i < party.size(); i++) {
								Companion c = party.get(i);
								c.performCombatAction();
								int compDmg = 15 + rand.nextInt(15);
								enemyHp -= compDmg;
								System.out.println(c.getName() + " dealt " + compDmg + " damage to the " + enemyName + "!");
								if (enemyHp <= 0) break;
							}
						}
						
						/** Enemy's Turn **/
						if(enemyHp > 0) {
							System.out.println(" Enemy's Turn ");
							int enemyRoll = rand.nextInt(20) + 1;
							int playerAC = 10 + playerStats.getBonus(playerStats.getDex());
							if (enemyRoll >= playerAC) {
								int enemyDmg = switch (enemyName) {
								case "Ancient Dragon" -> 25 + rand.nextInt(20);
								case "Troll" -> 15 + rand.nextInt(12);
								case "Forest Golem" -> 12 + rand.nextInt(10);
								case "Goblin" -> 10 + rand.nextInt(10);
								default -> 8 + rand.nextInt(8);
								};
								playerHp -= enemyDmg;
								System.out.println(enemyName + " rolled " + enemyRoll + " and hit you for " + enemyDmg + " damage!");
								}
							else {
								System.out.println(enemyName + " rolled " + enemyRoll + " and missed!");
							}
						}
		}
				
				// ----- Combat Outcome ----- //
					if (enemyHp <= 0) {
						System.out.println("\nVictory! You defeated the " + enemyName + "!");
						if(enemyName.equals("Ancient Dragon")) {
							System.out.println("======================");
							System.out.println("CONGRATULATIONS, " + playerName + "!");
							System.out.println("You have slain the Dracollo and saved the realm from sudden doom!");
							System.out.println("======================");
							return true;
						}
				}
					else {
						System.out.println("\nDefeat! You were overwhelmed by the " + enemyName + "...");
					}
					return false; //Continues the game
		}
	
	public static void main(String[] args) {
		Game game = new Game();
		game.start();

	}

}
	
