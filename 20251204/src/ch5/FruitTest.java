package ch5;

class Fruit {
	String name;
	String area;
	double price;
	
	public void setName(String name){
		this.name = name;
	}
	public String getName(){
		return this.name;
	}
	
	public void setArea(String area){
		this.area = area;
	}
	public String getArea(){
		return this.area;
	}
	
	public void setPrice(double price){
		this.price = price;
	}
	public double getPrice(){
		return this.price;
	}
}

public class FruitTest {
	public static void main(String[] args){
		Fruit f1 = new Fruit();
		Fruit f2 = new Fruit();
		Fruit f3 = new Fruit();
		
		f1.setName("苹果");
		f2.setName("梨");
		f3.setName("香蕉");
		
		f1.setArea("山东");
		f2.setArea("河北");
		f3.setArea("云南");
		
		f1.setPrice(1);
		f2.setPrice(2);
		f3.setPrice(1.5);
		
		System.out.println(f1.getName()+"，产地："+f1.getArea()+"单价："+f1.getPrice());
		System.out.println(f2.getName()+"，产地："+f2.getArea()+"单价："+f2.getPrice());
		System.out.println(f3.getName()+"，产地："+f3.getArea()+"单价："+f3.getPrice());
	}
}
