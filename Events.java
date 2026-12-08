/**
 * 
 */

/**
 * 
 */
public abstract class Events {
	protected String eventName;
	protected String description;
	
	public Events(String eventName, String description) {
		this.eventName = eventName;
		this.description = description;
	}
	
	public String getEventName() {
		return eventName;
	}
	
	public String getDescription() {
		return description;
	}
	
	public abstract void triggerEvent(Stats playerStats, TeamManager<Companion> party);
}

class PositiveEvent extends Events {
	private int statBonus;
	
	public PositiveEvent(String eventName, String description, int statBonus) {
		super(eventName, description);
		this.statBonus = statBonus;
	}
	
	@Override
	public void triggerEvent(Stats playerStats, TeamManager<Companion> party) {
		System.out.println("\n[Positive Event] " + eventName);
		System.out.println(description);
		System.out.println("You gain" + statBonus + " bonus!");
	}
}

class NegativeEvent extends Events {
	private int damageAmount;
	
	public NegativeEvent(String eventName, String description, int damageAmount) {
		super(eventName, description);
		this.damageAmount = damageAmount;
	}
	
	@Override
	public void triggerEvent(Stats playerStats, TeamManager<Companion> party) {
		System.out.println("\n[Negative Event] " + eventName);
		System.out.println(description);
		System.out.println("You took " + damageAmount + " of damage!");
	}
}
