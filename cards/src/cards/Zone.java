package cards;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

public class Zone {
	String name = "";
	int maxCards = 100;
	LinkedHashMap<String,Card> cardInstances = new LinkedHashMap<>();
	
	public Zone(String nm, int limit) {
		name = nm;
		maxCards = limit;
	}
	
	public Zone(String nm) {
		name = nm;
	}
	
	public int addToZone(Card c) {
		if(cardInstances.values().size() < maxCards) {
			cardInstances.put(c.getID(), c);
			return 0;
		}
		return 1;
		
	}
	
	public Card getFromPosition(int p) {
		// Get the iterator for the keySet
        Iterator<String> keyIterator = cardInstances.keySet().iterator();
        
        // Get the first key
        String k = "";
        for(int i = 0; i < p; i++) {
        	if(keyIterator.hasNext()) {
        		k = keyIterator.next();
        	}
        	else {
        		return null;
        	}
        }
        
		return cardInstances.get(k);
	}
	
	public Card removeFromZone(String id) {
		return cardInstances.remove(id);
	}
	
	public Card removeFromTop() {
		// Get the iterator for the keySet
        Iterator<String> keyIterator = cardInstances.keySet().iterator();
        
        // Get the first key
        String k = keyIterator.next();
		return cardInstances.remove(k);
	}
	
	public String peekFromTop() {
		// Get the iterator for the keySet
		if(cardInstances.isEmpty()) {
			return "EMPTY";
		}
        Iterator<String> keyIterator = cardInstances.keySet().iterator();
        
        // Get the first key
        String k = keyIterator.next();
		return cardInstances.get(k).getName();
	}
	
	public int getNumCards() {
		return cardInstances.size();
	}
	
	public ArrayList<String> getCardNames() {
		ArrayList<String> names = new ArrayList<>();
		for(BaseCard c : cardInstances.values())
			names.add(c.getName());
		
		return names;
	}
	
}
