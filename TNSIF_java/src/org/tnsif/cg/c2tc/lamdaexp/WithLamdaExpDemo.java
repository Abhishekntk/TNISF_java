package org.tnsif.cg.c2tc.lamdaexp;

interface Drawable1
{
	public void draw();
}
public class WithLamdaExpDemo {

	public static void main(String[] args) {
		int width=10;
		Drawable1 obj=()->{
			System.out.println("Drawing a width : "+width);
		};
		obj.draw();

	}

}



