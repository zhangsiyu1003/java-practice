package ch4;

class Equation {
	double a;
	double b;
	double c;
	double delt;
	public Equation(double a, double b, double c){
		this.a = a;
		this.b = b;
		this.c = c;
		this.delt = b * b - 4 * (a * c);
	}
	
	public void realRoot(){
		double x1 = 0 - this.b + Math.sqrt(this.delt)/(2 * this.a * 1.0);
		double x2 = 0 - this.b - Math.sqrt(this.delt)/(2 * this.a * 1.0);
		System.out.println("x1 = " + x1 + "£¬x2 = " + x2);
	}
	
	public void imaginaryRoot(){
		double x1R = 0 - this.b;
		double x1I = Math.sqrt(Math.abs(this.delt))/(2 * this.a * 1.0);
		System.out.println("x1 = " + x1R + "+" + x1I + "i£¬x2 = " + x1R + "-" + x1I + "i");
	}
	
	public void Root(){
		if(this.delt < 0){
			this.imaginaryRoot();
		}else{
			this.realRoot();
		}
	}
}

public class EquationTest {
	public static void main(String[] args){
		Equation e1 = new Equation(1,1,1);
		e1.Root();
	}
}
