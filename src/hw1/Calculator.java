package hw1;

public class Calculator {
	private double x;
	private double y;
	
	public Calculator() {
		super();
	} 
	public Calculator(double x,double y)throws CalException  {
		setCalculator(x,y);
	}
	
	public void getCalculator(){
		double cal=(Math.pow(x,y));
		System.out.println(x+"的"+y+"次方為："+cal);
	}
	
	public void setCalculator(double x,double y)throws CalException  {
		if(x>=0&&y>=0) {
			this.x=x;
			this.y=y;
		}else {
			throw new CalException("不能低於0");
		}
	}
	
}
