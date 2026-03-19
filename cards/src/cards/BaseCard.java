package cards;

abstract public class BaseCard {
	CardDefinition cardDefinition;
	String id = "0";
	
	public BaseCard() {
		
	}
	
	public BaseCard(final CardDefinition c, String idnum) {
		cardDefinition = c;
		id = c.getID() + idnum;
	}
	
	public String getID() {
		return id;
	}
	
	public String getName() {
		return cardDefinition.getName();
	}
}
