package hw1;

import java.io.*;

public class HomeWork7 {
	public static void main(String []args ) {
		try {
//			String str;
//			int countline=0;
//			int countChar=0;
//			File a=new File("/Users/jamie/Desktop/TKA102_JavaApp/Workspace/Sample.txt");
//			FileReader aa=new FileReader(a);
//			BufferedReader bb=new BufferedReader(aa);
//				while ((str=bb.readLine()) != null) {
//					System.out.println(str);
//					countChar+=str.length();
//					countline++;
//				}
//			bb.close();
//			aa.close();
//		System.out.println("取得大小"+a.length());
//		System.out.println("取得行數"+countline);
//		System.out.println("取得字數"+countChar);
		
		System.out.println(
		"請寫一隻程式,能夠亂數產生10個1~1000的整數,並寫入一個名為Data.txt的檔案裡 (請使用append功能讓每次執行結果都能被保存起來)");
		String path="/Users/jamie/Desktop/TKA102_JavaApp/Workspace/Data.txt";
		FileWriter data= new FileWriter(path,true);
		
		BufferedWriter data1=new BufferedWriter(data);
		
		for(int i=0;i<10;i++) {
			int num=(int)(Math.random()*1001);
			data1.write(num+"\t");
			System.out.print(num+" ");
		}
		System.out.println();
		data1.close();
		data.close();
		
//		System.out.println();
		
		
		
		
		
		
		
		
		
		
		
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
