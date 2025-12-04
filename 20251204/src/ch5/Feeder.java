package ch5;

interface Animal {
	void eat();
}

class Cat implements Animal{
	@Override
	public void eat(){
		System.out.println("猫吃鱼");
	}
}

class Dog implements Animal{
	@Override
	public void eat(){
		System.out.println("狗吃骨头");
	}

}

abstract class Food {
	String FoodName;
	
	public String getFoodName(){
		return this.FoodName;
	}
	
	public void setFoodName(String FoodName){
		this.FoodName = FoodName;
	}
}

class Fish extends Food{
	public Fish(){
		setFoodName("fish");
	}
	
	public void feed(){
		System.out.println("饲养员喂给猫：" + this.FoodName);
	}
}

class Bone extends Food{
	public Bone(){
		setFoodName("bone");
	}
	
	public void feed(){
		System.out.println("饲养员喂给狗：" + this.FoodName);
	}
}

public class Feeder {
	public static void main(String[] args){
		Cat c = new Cat();
		Dog d = new Dog();
		Fish f = new Fish();
		Bone b = new Bone();
		
		c.eat();
		f.feed();
		d.eat();
		b.feed();
	}
}
