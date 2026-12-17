package org.tnsif.cg.c2tc.statickeyworddemontation;

class LudoApp{
	
	static int maxPlayers;
	static int tokensPerPlayer;
	String playerName;
	
	//static block
	static
	{
		maxPlayers=6;
		tokensPerPlayer=4;
		System.out.println("Static block : ludo rules created");
		System.out.println("----------------");
	}
	LudoApp(String playerName)
	{
		this.playerName=playerName;
		System.out.println("Constructor: "+playerName+" joined");
	}
	void showPlayer()
	{
		System.out.println(playerName+" has "+tokensPerPlayer*3+"tokens ");
	}
}


public class StaticOnBlock {

	public static void main(String[] args) {
		LudoApp la1=new LudoApp("ravi");
		LudoApp la2=new LudoApp("meena");
		
		la1.showPlayer();
		la2.showPlayer();	
		System.out.println("--------");
		System.out.println("MAx players :"+LudoApp.maxPlayers);
	}

}
