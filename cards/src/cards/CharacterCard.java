package cards;

import cards.EnergyZone.Energy;

public class CharacterCard extends BaseCard{
	CardDefinition cardDefinition;
	String id = "0";
	public CharacterCard(final CardDefinition c, String idnum) {
		super(c,idnum);
	}
}
