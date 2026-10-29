package hw1;

import java.util.Scanner;

public class CalTest {

	public static void main(String[]args ) {
		Scanner a=new Scanner(System.in);
		System.out.println("請輸入數字、次方");
		while(true) {
			try { 
				double x=a.nextDouble();
				double y=a.nextDouble();
				Calculator p=new Calculator(x,y);
				p.getCalculator();
			}catch(CalException e){
				e.printStackTrace();
			}catch(Exception e) {
				System.out.println("請重新輸入！！！");
				a.nextLine();
			}
		}
	}
}
