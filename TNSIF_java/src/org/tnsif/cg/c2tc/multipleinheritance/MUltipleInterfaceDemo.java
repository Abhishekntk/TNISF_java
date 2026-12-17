package org.tnsif.cg.c2tc.multipleinheritance;

interface Camera
{
	void takePhoto();
}
interface MusicPlayer
{
	void playMusic();
}

class SmartPhone implements Camera,MusicPlayer
{

	@Override
	public void playMusic() {
		System.out.println("play the music in phone");
		
	}

	@Override
	public void takePhoto() {
		System.out.println("taking photo with phone ");
		
	}
	
}

public class MUltipleInterfaceDemo {

	public static void main(String[] args) {
		SmartPhone sp=new SmartPhone();
		sp.playMusic();
		sp.takePhoto();

	}

}
