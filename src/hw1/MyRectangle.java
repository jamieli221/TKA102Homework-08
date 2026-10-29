package hw1;

public class MyRectangle {
	private double width;
	private double depth;
	
	void setWidth(double width) {
		if(width>0) {
			this.width=width;
		}else {
			System.out.println("請輸入大於0的數");
		}
	}
	void setDepth(double depth) {
		if(depth>0) {
			this.depth=depth;
		}else {
			System.out.println("請輸入大於0的數");
		}
	}
	public double getArea() {
		double area=width*depth;
		return area;
	}
	
	public MyRectangle() {
		this(10.0,20.0);
	}
	public MyRectangle(double width,double depth) {
		setWidth(width);
		setDepth(depth);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
