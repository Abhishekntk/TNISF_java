package org.tnsif.cg.c2tc.lamdaexp;
interface Drawable
{
	public void draw();
}
class Test implements Drawable
{
    int width=10;
	@Override
	public void draw() {
		
		System.out.println("Drawing a width "+width);
	}
}
public class WithoutLambdaExpDemo {

	public static void main(String[] args) {
		Test test=new Test();
		test.draw();

	}

}
