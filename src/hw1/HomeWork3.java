package hw1;
import java.util.Scanner;


public class HomeWork3 {
	
	public static void main(String[] args) {
		System.out.println("==========triangle===========");
		Scanner triangle = new Scanner(System.in);
		System.out.println("input numbers:");
		
		int[] t=new int [3];
		for (int i=0;i<t.length;i++) {
			t[i]=triangle.nextInt();
		}
//		Arrays.sort(t);
		
//		System.out.println(Arrays.toString(t));
		
		if(t[0]+t[1]>t[2]) {
			if (t[0]== t[1] && t[1]== t[2]) {
				System.out.println("正三角型");
			}
			else if(t[0]== t[1] || t[1]== t[2]) {
				System.out.println("等腰三角型");
			}
			else if((t[0]*t[0]+t[1]*t[1])==(t[2]*t[2]))
			{
				System.out.println("直角三角形");
			}
			//短邊*短邊＋短邊*短邊=長邊*長邊
			else {
				System.out.println("其他三角形");
			}
		}else {
			System.out.println("不是三角形");
		}
		System.out.println("=========猜數字============");
		int x;
		x=(int)(Math.random()*20);
		System.out.println(x);
		
		Scanner person = new Scanner(System.in);
		System.out.println("請輸入數字:");
		
		while(person.hasNextInt()) {
		//person.hasNextInt(),先確認傳入的數字是否為整數，是的話(true)形成無窮迴圈
			int p=person.nextInt();
			//將傳入的值轉為int指定給p
			if (p==x) {
				System.out.println("答對～～");
				break;
			}else if (p>x) {
				System.out.println("答錯，請繼續輸入數字:(再低一點)");
			}else if (p<x) {
					System.out.println("答錯，請繼續輸入數字:(再高一點)");
			}
		}
		System.out.println("==========阿文真愛賭愛玩大樂透============");
		
		Scanner wen =new Scanner(System.in);
		//訂一個新的scanner
		System.out.println("請阿文輸入討厭的數字");
		int hate = wen.nextInt();
		
		int count=0;
		for(int i=1;i<=49;i++) {
			if (i%10!= hate && i/10!=hate) {
				count+=1;
			}
		}
		System.out.println("總共有"+count+"個");
	
		
		int index=0;
		int []number= new int[49];
		for(int i=1;i<=49;i++) {
			if (i%10!= hate && i/10!=hate) {
				number[index]=i;
				index=index+1;
				System.out.print(i+"\t");
			}
		}
		
	}	
}
