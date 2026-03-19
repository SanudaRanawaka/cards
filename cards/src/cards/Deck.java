package cards;
import java.util.HashMap;
import java.util.ArrayList;

public class Deck {
	private HashMap<String, CardDefinition> cards = new HashMap<>();
	private ArrayList<String> deckList = new ArrayList<>();
	private CardDefinition character;
	
	public Deck() {
		this.cards = new HashMap<String, CardDefinition>();
	}
	
	public HashMap<String, CardDefinition> getCards(){
		return this.cards;
	}
	
	public ArrayList<String> getDeckList(){
		return this.deckList;
	}
	
	public void addCard(CardDefinition c) {
		this.cards.put(c.getID(), c);
	}
	
	public void setCharacter(CardDefinition c) {
		this.character = c;
	}
	
	public void addToList(String id) {
		this.deckList.add(id);	
	}
	
	public CardDefinition getCard(String id) {
		return this.cards.get(id);
	}
	
	public CardDefinition getCharacter() {
		return this.character;
	}
}
