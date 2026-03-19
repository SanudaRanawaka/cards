package cards;

import cards.EnergyZone.Energy;

public class Card extends BaseCard {
		Energy costType;
		int cost = -1;
		boolean isPlayable = false;
	public Card(final CardDefinition c, String idnum) {
		super(c, idnum);
		costType = Energy.convert(c.getAttr("energy_type"));
		String s = c.getAttr("cost");
		if (!s.contains("X")&&!s.contains("?")) {
			cost = Integer.parseInt(s);
		}
	}
	
	public Energy getCostType() {
		return costType;
	}
	
	public int getCost() {
		return cost;
	}

}
