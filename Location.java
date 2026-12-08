/**
 * 
 */

/**
 * 
 */
import java.util.ArrayList;
import java.util.List;

public class Location {
	private String name;
	private int AreasCount;
	private Weather currentWeather;
	private Location subArea; /**has 1 extra area inside said location**/
	private List<Location> connectedLocations;/**Links to the specific main areas**/
	
	public Location(String name, int areasCount) {
		this.name = name;
		this.AreasCount = areasCount;
		this.currentWeather = Weather.rollWeather();/**automatically rolls weather on creation**/ 
		this.connectedLocations = new ArrayList<>();
	}
	
	/**Sets the extra area inside this location(like "Smilie's Tavern" inside "Town")**/
	public void setSubArea(Location subArea) {
		this.subArea = subArea;
		if(subArea != null) {
			subArea.addConnection(this);
		}
	}
	/**Links location to another Main Location**/
	public void addConnection(Location destination) {
		this.connectedLocations.add(destination);
	}
	
	/**Rolls fresh weather and prints status when entering**/
	public void enterLocation() {
		this.currentWeather = Weather.rollWeather();
		System.out.println("\n--- Entering: " + name + "---");
		System.out.println("The current weather conditions are: " + currentWeather);
		
		if(subArea != null) {
			System.out.println("Inside this area, you can explore: " + subArea.getName());
		}
	}
	
	public static ArrayList<Location> createWorld() {
		ArrayList<Location> world = new ArrayList<>();
		
		Location Town = new Location("Town", 2);
		Location Forest = new Location("Forest", 2);
		Location Mountain = new Location("Mountain", 2);
		Location Cave = new Location("Cave", 2);
		
		//SubAreas inside each location
		Town.setSubArea(new Location("Marketplace", 1));
		Forest.setSubArea(new Location("Deep Forest", 1));
		Mountain.setSubArea(new Location("Molten Peak", 1));
		Cave.setSubArea(new Location("Crystal Cavern", 1));
		
		/**Links main locations to each other**/
		Town.addConnection(Forest);
		Town.addConnection(Mountain);
		
		Forest.addConnection(Town);
		Forest.addConnection(Cave);
		
		Mountain.addConnection(Town);
		Mountain.addConnection(Cave);
		
		Cave.addConnection(Forest);
		Cave.addConnection(Mountain);
		
		world.add(Town);
		world.add(Forest);
		world.add(Mountain);
		world.add(Cave);
		
		return world;	
	}

	/**
	 * @return the areasCount
	 */
	public int getAreasCount() {
		return AreasCount;
	}

	/**
	 * @param areasCount the areasCount to set
	 */
	public void setAreasCount(int areasCount) {
		AreasCount = areasCount;
	}

	/**
	 * @return the currentWeather
	 */
	public Weather getCurrentWeather() {
		return currentWeather;
	}

	/**
	 * @param currentWeather the currentWeather to set
	 */
	public void setCurrentWeather(Weather currentWeather) {
		this.currentWeather = currentWeather;
	}

	/**
	 * @return the connectedLocations
	 */
	public List<Location> getConnectedLocations() {
		return connectedLocations;
	}

	/**
	 * @param connectedLocations the connectedLocations to set
	 */
	public void setConnectedLocations(List<Location> connectedLocations) {
		this.connectedLocations = connectedLocations;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @return the subArea
	 */
	public Location getSubArea() {
		return subArea;
	}
	
	@Override
	public String toString() {
		return name;
	}
	
	
}