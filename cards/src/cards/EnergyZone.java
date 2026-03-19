package cards;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import cards.Game.Action;

public class EnergyZone {
	HashMap<Energy,Integer> energyPool = new HashMap<>();
	int totalEnergy = 0;
	enum Energy {
		  FIRE,WATER,EARTH,LIGHTNING,WIND,OMNI,NEUTRAL;
	
		  public static Energy convert(String s) {
			  if(s==null) {
				  return Energy.NEUTRAL;
			  }
			  
			  if(s.contains("FIRE")) {
				  return Energy.FIRE;
			  }
			  else if(s.contains("WIND")) {
				  return Energy.WIND;
			  }
			  else if(s.contains("LIGHTNING")) {
				  return Energy.LIGHTNING;
			  }
			  else if(s.contains("EARTH")) {
				  return Energy.EARTH;
			  }
			  else if(s.contains("WATER")) {
				  return Energy.WATER;
			  }
			  else {
				  return Energy.NEUTRAL;
			  }
			  
		  }
	
	}
	ArrayList<Energy> generatorTypes = new ArrayList<>();
	int generatorStrength = 1;
	public EnergyZone(Energy[] types,int strength) {
		generatorStrength = strength;
		for(Energy e:types) {
			generatorTypes.add(e);
		}
	}
	
	public void generate() {
		for(int i = 0; i < generatorStrength;i++) {
			Energy e = generatorTypes.get((int)(Math.random()*generatorTypes.size()));
			Integer currentE = energyPool.get(e);
			if(currentE != null) {
				energyPool.put(e, currentE+1);
			}
			else {
				energyPool.put(e, 1);
			}
			totalEnergy += 1;
		}
	}
	// i guess ofr now only need 1 type
	public int useEnergy(Energy type,int amount) {
		// Specific energy
		// check if we have and then decrease
		if(amount > totalEnergy) {
			return 1;
		}
		
		if(type == Energy.NEUTRAL) {
			return useNeutralEnergy(type,amount);
		}
		
		
		Integer res = energyPool.get(type);
		
		// if neutral select and remove em
		if(res!= null) {
			if(res>= amount) {
				energyPool.put(type, res-amount);
				totalEnergy -= amount;
				return 0;
			}
		}
		return 1;
	}
	
	public int useNeutralEnergy(Energy type,int amount) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.printf("select %d energy\n",amount);
		System.out.println(energyPool);
		String choice = scanner.next();
		System.out.println("choice is: \"" + choice + "\"");
		String[] s = choice.split(",");
		for(int index = 0; index < amount; index++) {
			Energy e = Energy.convert(s[index]);
			Integer res = energyPool.get(e);
			energyPool.put(e, res-1);
		}
		
		Integer res = energyPool.get(type);

		return 0;
	}
}
