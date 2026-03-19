package cards;

import java.util.Scanner;

import app.App;
import cards.EnergyZone.Energy;

// so i guess have event triggers that card can sub to?
// P1SETUP, so P1Kakashieffect sub
// request condition check
// if check good request play or activate

public class Game {
	enum Action{
		PLAY
	}
	Field p0field;
	Field p1field;
	int currentPlayer = 0;
	int turn = 0;
	
	public static Deck createDeck(String deckName) {
		DeckBuilder dbuild = new DeckBuilder();
		dbuild.initNewDeck();
		dbuild.currentDeckList = dbuild.loadFromFile("data/deckFiles/",deckName);
		dbuild.createCards();
		Deck deck = dbuild.currentDeck;
		return deck;
	}
	
	public void buildField1(Deck d) {
		p0field = new Field(d,"Player1");
	}
	
	public void buildField2(Deck d) {
		p1field = new Field(d,"Player2");
	}
	
	public void turnZero() {
		p0field.draw(5);
		p1field.draw(5);
		for(int i = 0; i < 5;i++) {
			p0field.energyZone.generate();
			p1field.energyZone.generate();
		}
		this.currentPlayer = coinFlip();
		initialPhase();
	}
	
	public int coinFlip() {
		// 0 to 0.999 into 0 to 1.99998
		return (int)(Math.random()*2);
	}
	
	public Field getPlayer(int i) {
		if(i == 0) {
			return p0field;
		}
		return p1field;
	}
	
	public void initialPhase() {
		Field p = getPlayer(currentPlayer);
		System.out.print(p.owner);
		System.out.println("'s turn");
		p.draw(1);
		p0field.energyZone.generate();
		p1field.energyZone.generate();
		
		updateField(p);
		
		p.printField();
		setupPhase(p);
	}
	
	//move this to field
	public void updateField(Field p) {
		for(Card c:p.hand.cardInstances.values()) {
			setCardCanPlay(p,c);
		}
	}
	
	public void setupPhase(Field player) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("select cards to play, choose 'e' to end");
		String choice = scanner.next();
		System.out.println("choice is: \"" + choice + "\"");
		if(choice.contains("e")){
			System.out.println("end setup phase");// Output user input
			attackPhase(player);
		}
		else {
			request(player,"hand",Action.PLAY,Integer.parseInt(choice));
			setupPhase(player);
		}
		
	}
	
	public void attackPhase(Field p) {
		System.out.println("enter attack phase");
	}
	
	public void endPhase() {
		System.out.println("enter end phase");
	}
	
	public void request(Field p, String from, Action a, int i) {
		// maybe store cardefinitions here as well
		if(a == Action.PLAY) {
			Card c = (Card)p.getZone(from).getFromPosition(i);
			System.out.println(c);
			playCard(p,c);
		}
	}
	
	public Zone getDestinationInput(Field p, Card c) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("select the zone to play");
		String choice = scanner.next();
		System.out.println("choice is: \"" + choice + "\"");
		if(choice.contains("actionL")) {
			return p.actionL;
		}
		if(choice.contains("actionR")) {
			return p.actionR;
		}
		if(choice.contains("loadL")) {
			return p.loadL;
		}
		if(choice.contains("loadC")) {
			return p.loadC;
		}
		if(choice.contains("loadR")) {
			return p.loadR;
		}
		return p.graveyard;
	}
	
	public void playCard(Field p, Card c) {
		if(c!= null) {
			if(c.isPlayable){
				
				if(p.energyZone.useEnergy(c.getCostType(), c.getCost())==0) {
					System.out.println(c.getName() + " is played");
					System.out.println(c.getCostType());
					System.out.println(c.getCost());
					if(getDestinationInput(p,c).addToZone(p.hand.removeFromZone(c.getID()))==1) {
						// didnt work, add back
						System.out.println("zone is full, undoing action...");
						p.hand.addToZone(c);
						p.energyZone.useEnergy(c.getCostType(), -1*c.getCost());
					};
					updateField(p);
					p.printField();
				}
				
				
				return;
			}
			System.out.println(c.getName() + " is not playable");
		}
		else {
			System.out.println("no such card");
		}
		
	}
	
	public void setCardCanPlay(Field p, Card c) {
		Energy e = c.getCostType();
		c.isPlayable = false;
		//do neutral later
		if(p.energyZone.totalEnergy < c.getCost()) {
			return;
		}
		c.isPlayable = true;
	}
	
	public static void main(String[] args) {
		// for now start game
		// choose player deck
		// choose enemy deck
		// start battle
		// coin flip + first turn
		
		// have game be responsible for cross field interations?
		//
		
		Game game = new Game();
		
		Deck p1Deck = Game.createDeck("kakashi");
		Deck p2Deck = Game.createDeck("kakashi");
		
		game.buildField1(p1Deck);
		game.buildField2(p2Deck);
		
		game.turnZero();
		
		
		
		
	}
	
}

 