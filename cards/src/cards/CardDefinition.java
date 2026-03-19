package cards;

import java.util.ArrayList;
import java.util.HashMap;

public class CardDefinition {
	private String name = "";
	private String id = "";
	private String type = "Base";
	private String img =  "";
	private HashMap<String,String> attrMap = new HashMap<>();
	
	public CardDefinition() {
		name = "default card";
	}
	
	public CardDefinition(String t) {
		this.type = t;
	}
	
	public CardDefinition(String id,ArrayList<String> data) {
		this.id = id;
		this.type = data.get(0).split(":")[1].trim();
		this.name = data.get(1).split(":")[1].trim();
		this.img = data.get(2).split(":")[1].trim();
		String[] info;
		for(int i = 3;i < data.size();i++) {
			String d = data.get(i);
			if(d.contains("badges")){
				
			}
			else if (d.contains("effects")){
				
			}
			else {
				info = d.split(":");
				attrMap.put(info[0], info[1].trim());
			}
		}
		
	}
	
	public String getName() {
		return this.name;
	}
	
	public void setName(String n) {
		this.name = n;
	}
	
	public String getID() {
		return this.id;
	}
	
	public void setID(String i) {
		this.id = i;
	}
	
	public String getType() {
		return this.type;
	}
	
	public String getAttr(String key) {
		System.out.println(key);
		return this.attrMap.get(key);
	}
	
	public String getImg() {
		return this.img;
	}
}
