package hw1;
import java.util.*;
import java.lang.String;
public class HomeWork4 {
	public static void main(String []args) {
//		System.out.println("取出比平均值高的數字");
//		int[]a= {29,100,39,41,50,8,66,77,95,15};
//		int sum=0;
//		for(int i=0;i<a.length;i++) {
//			sum+=a[i];
//		}
//		int avg =sum/a.length;
////		System.out.print(avg);
//		for(int i=0;i<a.length;i++) {
//			if (a[i]>avg) {
//				System.out.print(a[i]+"\t");
//			}
//		}
//		System.out.println();
//		System.out.println("======================");
//		
//		System.out.println("字串反過來"); 
//		//StringBuilder 字串產生器 、reverse()反向
//		StringBuilder hello=new StringBuilder("Hello World");
//		System.out.println(hello.reverse().toString());
////		System.out.println("======================");
//		
//		System.out.println("有個字串陣列如下 (八大行星):"); 
//		//toCharArray()將字轉為字元  .equals()文字比較
//		String star="mercury,venus,earth,mars,jupiter,saturn,uranus,neptune";
//		char[] eclipse = star.toCharArray();
//		
////		System.out.print(eclipse);
//		int countEclipse=0;
//		for(int i=0;i<eclipse.length;i++) {
//			if(eclipse[i]=='a') {
//				countEclipse+=1;
//			}else if(eclipse[i]=='e'){
//				countEclipse+=1;
//			}else if(eclipse[i]=='i'){
//				countEclipse+=1;
//			}else if(eclipse[i]=='o'){
//				countEclipse+=1;
//			}else if(eclipse[i]=='u'){
//				countEclipse+=1;
//			}
//			
//		}
//		System.out.println(countEclipse);
//		System.out.println("======================");
//		System.out.println("阿文上班時忘了帶錢包,想要向同事借錢");
//		
//		Scanner wen =new Scanner(System.in);
//		System.out.println("請輸入借多少錢");
//		int borrow = wen.nextInt();
//		int [][] colleague = {
//				{25,2500},
//				{32,800},
//				{8,500},
//				{19,1000},
//				{27,1200}
//		};
//		int count=0;
//		for(int i=0;i<colleague.length;i++) {
//			if (colleague[i][1]>=borrow) {
//				System.out.println(colleague[i][0]);
//			count++;
//			}
//		}
//		System.out.println("總共有"+count+"人");
//		System.out.println();
//System.out.println("請設計由鍵盤輸入三個整數,分別代表西元yyyy年,mm月,dd日,執行後會顯示是該年的第幾天");
//	
//		
//		Scanner day =new Scanner (System.in);
//		System.out.println("請輸入西元年/月/日");
//		int year=day.nextInt();
//		int month=day.nextInt();
//		int days=day.nextInt();
//		int []monthdays= {0,31,28,31,30,31,31,30,31,30,31,30,31};
//		if(year%4==0||100%4==0) {
//			monthdays[2]=29;
//		}
//		if(month<=0||month>12) {
//			System.out.println("月份輸入錯誤請重新輸入");
//		}
//		int totaldays=0;
//		for (int i=1;i<month;i++) {
//			totaldays=totaldays+monthdays[i];
//		}
//		totaldays+=days;
//
//		System.out.println(totaldays);
//		System.out.println();
//		System.out.println("");
		System.out.println("請算出每位同學考最高分的次數");
		
		int [][]students = {
				{10,35,40,100,90,85,75,70},
				{37,75,77,89,64,75,70,95},
				{100,70,79,90,75,70,79,90},
				{77,95,70,89,60,75,85,89},
				{98,70,89,90,75,90,89,90},
				{90,80,100,75,50,20,99,75}
		};
		
		int[]maxCount= {0,0,0,0,0,0,0,0};
		for(int i=0;i<=5;i++) { //同學
			
			int score=0;
			for(int j=0;j<=7;j++) { //小考
				
				if (students[i][j]>score) {
					score=students[i][j];
				}
				
			}
			for (int j=0;j<=5;j++) {
				if (students[i][j]==score) {
					maxCount[i]++;
				}
				
			}	
		}		
		System.out.println(Arrays.toString(maxCount));
		
	}
}
