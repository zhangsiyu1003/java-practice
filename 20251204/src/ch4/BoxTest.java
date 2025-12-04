package ch4;

class Box {
	private double width;
	private double length;
	private double height;
	
	public Box(double width,double length,double height){
		this.width = width;
		this.length = length;
		this.height = height;
	}
	
	public void showBox(){
		System.out.println("width£º" + this.width + 
				"\nlength£º" + this.length + 
				"\nheight£º" + this.height);
	}
}

public class BoxTest {
	public static void main(String[] args){
		Box b = new Box(3.0,5.0,4.0);
		b.showBox();
	}
}
