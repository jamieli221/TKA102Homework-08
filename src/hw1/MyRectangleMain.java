package hw1;

public class MyRectangleMain {
	public static void main(String[]args) {
		MyRectangle a=new MyRectangle(10,20);
		MyRectangle b=new MyRectangle();
		
		System.out.println("總面積為"+a.getArea());
		System.out.println("總面積為"+b.getArea());	
		
		
	}
}
