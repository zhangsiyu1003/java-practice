package ch4;

class Calculate {
	static int x;
	static int y;
	
	public Calculate(int x,int y){
		Calculate.x = x;
		Calculate.y = y;
	}
	
	public void add(){
		int ret = Calculate.x + Calculate.y;
		System.out.println(Calculate.x + "+" + Calculate.y + "=" + ret);
	}
	
	public void sub(){
		int ret = Calculate.x - Calculate.y;
		System.out.println(Calculate.x + "-" + Calculate.y + "=" + ret);
	}
	
	public void mul(){
		int ret = Calculate.x * Calculate.y;
		System.out.println(Calculate.x + "*" + Calculate.y + "=" + ret);
	}
	
	public void div(){
		double ret = Calculate.x / (Calculate.y*1.0);
		System.out.println(Calculate.x + "/" + Calculate.y + "=" + ret);
	}
}

public class CalculateTest {
	public static void main(String[] args){
		Calculate c = new Calculate(5,2);
		c.add();
		c.sub();
		c.mul();
		c.div();
	}
}
