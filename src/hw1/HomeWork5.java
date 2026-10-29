package hw1;

import java.util.Arrays;
import java.util.Scanner;

public class HomeWork5 {
	public static void starSquare(int width, int height) {
		if(width>0&&height>0) {
			for(int i=0;i<height;i++) {
				for(int j=0;j<width;j++) {
					System.out.print("*");
				}
				System.out.println();
			}
		}else {
			System.out.println("寬與高必須大0");
		}
	}
	
	public static double randAvg(int []data) {
		double sum=0.0;
		for(int i=0;i<data.length;i++) {
			sum+=data[i];
		}
		double avg=sum/data.length;
		return avg;
	}
	
	public int maxElement(int [][]data) {
		int max=data[0][0];
		for(int i=0;i<data.length;i++) {
			for (int j=0;j<data[i].length;j++) {
				if(data[i][j]>max) {
					max=data[i][j];
				}
			}
		}
		return max;
	}
	public double maxElement(double data[][]) {
		double max=data[0][0];
		for(int i=0;i<data.length;i++) {
			for(int j=0;j<data[i].length;j++) {
				if(data[i][j]>max) {
					max=data[i][j];
				}
			}
		}
		return max;
	}
//	
	public char[] genAuthCode() {
		char[]code =new char[8];
		for(int i=0;i<8;i++) {
			int x=(int)(Math.random()*3);
			switch(x){
			case 0:
				code[i]=(char)((Math.random()*10)+48);
				break;
			case 1:
				code[i]=(char)((Math.random()*26)+65);
				break;
			case 2:
				code[i]=(char)((Math.random()*26)+97);
				break;
			}
		}
		
	return code;
	}
	public static void main(String []args) {
//		System.out.println("請設計一個方法為starSquare(int width, int height),當使用者鍵盤輸入寬與高時,即會印出對應的*長方形");
//		Scanner	scanner=new Scanner(System.in);
//		System.out.println("請輸入寬與高");
//		int width=scanner.nextInt();
//		int height=scanner.nextInt();
//		
//		
//		starSquare(width,height);
//		scanner.close();
//	System.out.println("設計一個方法為randAvg(),從10個 0~100(含100)的整數亂數中取平均值並印出這10個亂數與平均值,如圖:");
//	
//		int[] x=new int[10];
//		for(int i=0;i<x.length;i++) {
//			x[i]=(int)(Math.random()*101);
//			System.out.print(x[i]);
//			System.out.print("\t");
//		}
//		System.out.println("\n"+"平均數為"+randAvg(x));;
//		
System.out.println(
"利用Overloading,設計兩個方法int maxElement(int x[][])與double maxElement(double x[][]),\n可以找出二維陣列的最大值並回傳");
	int[][]intArray= {
			{1,2,3,4},
			{6,7,8,1}
	};
	double [][]doubleArray= {
			{1.3,1.5,1.8,1.95},
			{2.4567890,2.0,1.5,2.2}
	};
	HomeWork5 testmax=new HomeWork5();
	System.out.println(testmax.maxElement(intArray));
	System.out.println(testmax.maxElement(doubleArray));


	System.out.println("隨機碼");	
		HomeWork5 x=new HomeWork5();
		System.out.println(x.genAuthCode());
	
	}
	
}
