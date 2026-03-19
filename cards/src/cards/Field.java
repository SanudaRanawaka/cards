package cards;

import java.util.ArrayList;

import cards.EnergyZone.Energy;

public class Field {
	public Zone graveyard = new Zone("Graveyard");
	public Zone deck = new Zone("Deck");
	public CharacterCard character;
	public Zone actionL = new Zone("Action",1);
	public Zone actionR = new Zone("Action",1);
	public Zone loadL = new Zone("Load",1);
	public Zone loadC = new Zone("Load",1);
	public Zone loadR = new Zone("Load",1);
	public Zone hand = new Zone("Hand");
	public String owner = "";
	public EnergyZone energyZone;
	
	public Field(Deck d,String o) {
		owner = o;
		ArrayList<String>deckList = d.getDeckList();
		int it = 0;
		while(deckList.size()>0) {
			it+= 1;
			int i = (int) (Math.random()*deckList.size());
			String id = deckList.remove(i);
			CardDefinition c = d.getCard(id);
			Card ci = new Card(c,Integer.toString(it));
			deck.addToZone(ci);
		}
		CharacterCard ci = new CharacterCard(d.getCharacter(),Integer.toString(0));
		setCharacter(ci);
	}
	
	public void setCharacter(CharacterCard ci) {
		// temporary
		character = ci;
		Energy[] e = {Energy.FIRE,Energy.LIGHTNING,Energy.EARTH};
		setEnergyZone(e,1);
	}
	
	public void setEnergyZone(Energy[] types,int gensPerTurn) {
		energyZone = new EnergyZone(types,gensPerTurn);
	}
	
	public void draw(int numdraws) {
		for(int i = 0; i < numdraws; i++) {
			Card c = deck.removeFromTop();
			hand.addToZone(c);
		}
		
	}
	
	public Zone getZone(String name) {
		if(name == "hand") {
			return hand;
		}
		return deck;
	}
	
	
	public void print() {
		System.out.println(owner + "'s Field");
		
		System.out.println("Deck");
		System.out.print(deck.cardInstances.size());
		System.out.println(" cards");
		System.out.println(deck.cardInstances);
		
		System.out.println("Hand");
		System.out.print(hand.cardInstances.size());
		System.out.println(" cards");
		System.out.println(hand.cardInstances);	
	}
	
	public void printField() {
		System.out.println(owner + "'s Field");
		
		System.out.println("action\tchara\taction\tdeck");
		System.out.printf("%s\t%s\t%s\t %d\n\n",actionL.peekFromTop(),character.getName(),actionR.peekFromTop(),deck.getNumCards());
		
		System.out.println("load\tload\tload\tdiscard");
		System.out.printf("%s\t%s\t%s\t%d\n\n",loadL.peekFromTop(),loadC.peekFromTop(),loadR.peekFromTop(),graveyard.getNumCards());
		
		System.out.println("energy");
		System.out.println(energyZone.energyPool);
		System.out.println();
		
		System.out.println("hand");
		System.out.println(hand.getCardNames());
	}
}
