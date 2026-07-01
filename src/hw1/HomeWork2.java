package hw1;

public class HomeWork2 {
	
	public static void main(String[] args){
		System.out.println("偶數1~1000");
		
		for (int even=0; even<=1000 ;even++) {
			if (even % 2==0)
				System.out.println(even);
		}
		
		System.out.println("=====1~10連乘=====");
		int i=1;
		for (int j=1; j <= 10; j++) 
			i*=j;
			System.out.println(i);
	
	
		System.out.println("=====while 1~10連乘績=====");
		int w =1;
		int h =1;
		while (w<=10) {
			h=h*w;
			w++;
		}
		System.out.println(h);
		
		
		System.out.println("輸出結果1,4,9,16,25,36,49....~100");
		for (int a=1;a<=10;a++) {
			int b=a*a;
				System.out.println(b);
		}
		
		System.out.println("(1 ~ 49),但他不喜歡有4的數字,不論是個位數或是十位數。");
		int countz=0;
		for(int z=1;z<=49;z++) {
			
			int sd=z%10;
			int td=z/10;
			
			if ( sd!=4 && td!=4) {
				System.out.println(z);
				countz++;	
			}
		}
		System.out.println("共有"+countz);
		
		System.out.println("=====數字結果輸出=====");
		for (int one=10;one>=1 ;one=one-1) {
			System.out.println();
			for(int two=1;two<=one;two++) {
				System.out.print(two);
			}
		}
		System.out.println();
		System.out.println("=====英文結果輸出=====");
		
		for (int ii=0;ii<=6;ii++){
			char k='A';
			char c=k;
					
			for (int j=0; j<=ii;j++){
				System.out.print(c);
			}
			System.out.println();
		}
		System.out.println("======for+while=======");
		
		for (int k=1;k<=9;k++) {
			int k1=1;
			while (k1<=9) {
				System.out.print(k+"x"+k1+"="+k*k1 + "\t");
				k1++;
			}
			System.out.println();
		}
		System.out.println("======for+do...while=======");
		for (int d1=1;d1<=9;d1++) {
			int d2=1;
			do {
				System.out.print(d1+"*"+d2+"="+d1*d2+"\t");
				d2++;
			}while(d2<=9);
			System.out.println();
		}
		System.out.println("======while+do...while=======");
		int wd=1;
		while (wd<=9) {
			int wd1=1;
			do {System.out.print(wd+"*"+wd1+"="+wd*wd1+"\t");
				wd1++;
			} while(wd1<=9);
			wd++;
				System.out.println();
		}	
		

	
		int sum=1;
		do {
			System.out.println(sum);
			sum+=2;
		} while (sum <= 100);
			

		
			int sum1 = 0;   
	        int count;
	        for (count = 1; count <= 10; count++) 
	              sum1 += count;  //sum=sum=count
	        System.out.println(count);
		

		
		System.out.println("課堂老師示範");
		for (int n=1;n<=5;n++){
			for (int j=1; j<=n;j++){
				System.out.print("*");
			}
			System.out.println();
		}
		
		
	}
}