import java.util.Random;
public enum Weather {
	CLEAR("Clear Skies", "Visability is high. Party recieves a +1 bonus to Dexterity checks.", 1), 
	FOG("Dense Fog", "Thick mist obscures the path. Dexterity checks suffer a -2 penalty.", -2), 
	RAIN("Heavy Rain", "Slick terrain slows travel. Agility checks suffer a -1 penalty.", -1);
	
	private final String label;
	private final String effectDescription;
	private final int modifier;
	private static final Random rand = new Random();
	
	Weather(String label, String effectDescription, int modifier){
		this.label = label;
		this.effectDescription = effectDescription;
		this.modifier = modifier;
	}
	
	public static Weather rollWeather() {
		int roll = rand.nextInt(20) + 1;
		if (roll <= 5) {
			return RAIN;
		}
		else if (roll <= 15) {
			return FOG;
		}
		else {
			return CLEAR;
		}
	}

	/**
	 * @return the label
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * @return the effectDescription
	 */
	public String getEffectDescription() {
		return effectDescription;
	}

	/**
	 * @return the modifier
	 */
	public int getModifier() {
		return modifier;
	}
	
}
