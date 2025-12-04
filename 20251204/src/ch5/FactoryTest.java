package ch5;

abstract class Factory {
	public abstract void production();
}

class FactoryPhone extends Factory{
	@Override
	public void production(){
		System.out.println("手机厂生产的是手机");
	}
}

class FactoryClothes extends Factory{
	@Override
	public void production(){
		System.out.println("服装厂生产的是衣服");
	}
}

public class FactoryTest {
	public static void main(String[] args){
		Factory fp = new FactoryPhone();
		Factory fc = new FactoryClothes();
		
		fp.production();
		fc.production();
	}
}
