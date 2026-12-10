package org.tnsif.cg.c2tc.oops;

class PubgPlayer{
	int playerID;
	String playerName;
	String playerType;
	int health;
	//default constructor
	PubgPlayer()
	{
		playerID=0;
	    playerName="playerName";
		playerType="playerType";
		health=90;
	}
	PubgPlayer(int playerID,String playerName,String playerType,int health){
		
		this.playerID=0;
		this.playerName=playerName;
		this.playerType=playerType;
		this.health=health;
	}
	void displayPlayer() {
		System.out.println("player id: "+playerID);
		System.out.println("player name: "+playerName);
		System.out.println("player type: "+playerType);
		System.out.println("player health: "+health);
		
	}
}
public class ConstructorDemo {

	public static void main(String[] args) {
		PubgPlayer pg1=new PubgPlayer();
		System.out.println("Registerd player:");
		pg1.displayPlayer();
		
		
		PubgPlayer pg2=new PubgPlayer(12,"hema","pro",60);
		System.out.println("Registerd player:");
		pg2.displayPlayer();
		
	}

}
