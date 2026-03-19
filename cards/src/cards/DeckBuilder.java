package cards;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;
public class DeckBuilder {
	
	Deck currentDeck;
	ArrayList<String> currentDeckList;
	
	public ArrayList<String> loadFromFile(String prefix, String filename) {
		filename = prefix+filename + ".txt";
		Scanner s = null;
		ArrayList<String> data = new ArrayList<String>();
		try {
			s = new Scanner(new BufferedReader(
			new FileReader(filename)));
			s.useDelimiter("\n");
				while(s.hasNext()) {
					data.add(s.next());
				}
					
		}
		catch(FileNotFoundException e) {
			System.out.println("File not Found");
		}
		finally {
			if(s != null)
				s.close();
			}
		
		return data;
		
	}
	
	public void initNewDeck() {
		this.currentDeck = new Deck();
	}
	
	public void createCards() {
		for (String cdetails : this.currentDeckList) {
			if(!(cdetails == null)) {
				addCard(cdetails);
			}
		}
	}
	
	// maybe use class for what it contains like CHaracter, Entity, Action
	// and interface for where it can be placed?
	private void addCard(String s) {
		String[] p = s.split(":");
		ArrayList<String> data = loadFromFile("data/cards/"+p[0]+"/",p[1]);
		
		
		
		
		if(data.get(0).contains("character")) {
			this.currentDeck.setCharacter(new CardDefinition(p[1],data));
		}
		else {
			this.currentDeck.addCard(new CardDefinition(p[1],data));
			for(int i =  0; i < Integer.parseInt(p[2]);i++) {
				this.currentDeck.addToList(p[1]);
			}
		}
	}
		
	
	/*public CharacterCard createCharacterCard(ArrayList<String>info) {
		CharacterCard c = new CharacterCard();
		return c;
	}*/
	
}
