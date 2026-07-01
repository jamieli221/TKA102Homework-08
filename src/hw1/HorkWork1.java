package hw1;

public class HorkWork1 {
	public static void main(String[] args){
		//和與積
		int a=12;
		int b=6;
		int sum=a+b;
		int product=a*b;
		System.out.println(sum);
		System.out.println(product);
		//幾打蛋
		int eggs=200;
		int dozen=12;
		System.out.println("總共是"+eggs/dozen+"打"+"剩餘"+eggs%dozen+"顆");
		
		System.out.println("=======================");
		
		//256559	秒為幾天 day/hour/minute/second
//		double seconds=256559;
//		double minutes=seconds/60%60;
//		double hours=minutes%60;
//		int day=24;
//		double Minute=second/minutes;
//		double Hour=second%minutes;
//		double 
//		
		
//		System.out.println((int)minutes+"分");
//		System.out.println(hours);
//		
		System.out.println("=======================");
		//圓周率
		double pi=3.1415;  //圓周率
		double radius=5;  //半徑
		System.out.println("圓面積"+radius*radius*pi); 
		System.out.println("圓周長"+(radius*2*radius));
		
		System.out.println("=======================");
//		銀行存錢   interest ＝利率
		double rate=0.02+1;  //底數
		double person=1500000;
		int years=10; //指數
		
		System.out.println(person*Math.pow(rate,years));
		
		double R =1+0.02;
		double someone=1.5e6;
		double year =1;
		double A =someone*R*year;
		double S =A*R*R*R*R*R*R*R*R*R;
		
		System.out.println(S);
		
		
		System.out.println("=======================");
		//運算式結果 解釋
		
		System.out.println(5+5); //兩者皆為int，所以可以直接運算
		System.out.println(5+'5'); //int 5+Unicode 53
//		System.out.println((int)'5');
		System.out.println(5+"5"); // int+string
		
		
		
		
		
		
	}
	
	
	
	
	

	
	
		
	
	
	
	
	
	
	
}

