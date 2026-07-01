package hw1;

public class TestNumbers {


	public static void main(String [] args) {
		for (int i =0;i<=100;i++)
			if (i % 4 ==0)
				System.out.println("4的倍數為："+i);
		
		System.out.print("\n");
				
		for(int i=0;i<=100;i+=4)
			System.out.print(i+" ");
		
		
		
		
	}
}
