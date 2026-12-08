/**
 * 
 */
import java.util.ArrayList;
/**
 * 
 */
	public class TeamManager<T> {
		private ArrayList<T> party;
		private static final int MaxSize = 3;
		
		public TeamManager() {
			party = new ArrayList<>();
		}
		
		public boolean add(T companion) {
			if (party.size() >= MaxSize || companion == null) {
				System.out.println("Party is full! Max is " + MaxSize + ".");
				return false;
			}
			party.add(companion);
			return true;
		}
		
		public boolean remove(T companion) {
			return party.remove(companion);
		}
		
		public T remove(int index) {
			if(index < 0 || index >= party.size()) {
				return null;
			}
			return party.remove(index);
		}
		
		public T get(int index) {
			if(index < 0 || index >= party.size()) {
				return null;
			}
			return party.get(index);
		}
		
		public int size() {
			return party.size();
		}
		
		public boolean isFull() {
			return party.size() >= MaxSize;
		}
		
		public void displayAll() {
			if(party.isEmpty()) {
				System.out.println("No companions in your party.");
				return;
			}
			
			for(int i = 0; i < party.size(); i++) {
				System.out.println((i+1) + ". " + party.get(i));
			}
		}
	}
