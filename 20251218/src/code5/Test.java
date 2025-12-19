package code5;

abstract class Person{
	private String name;
	private int age;
	public Person(){}
	public Person(String name, int age){
		this.name = name;
		this.age = age;
	}
	public String getName(){
		return name;
	}
	public void setName(String name){
		this.name = name;
	}
	public int getAge(){
		return age;
	}
	public void setAge(int age){
		this.age = age;
	}
}

abstract class Sporter extends Person{
	public Sporter(){}
	public Sporter(String name, int age){
		super(name, age);
	}
	public abstract void study();
}

abstract class Coach extends Person{
	public Coach(){}
	public Coach(String name, int age){
		super(name, age);
	}
	public abstract void teach();
}

interface English{
	public abstract void speakEnglish();
}

class PingPangSporter extends Sporter implements English{
	public PingPangSporter(){};
	public PingPangSporter(String name, int age){
		super(name,age);
	}
	@Override
	public void speakEnglish(){
		System.out.println("乒乓球运动员在说英语");
	}
	@Override
	public void study(){
		System.out.println("乒乓球运动员在学习打乒乓球");
	}
}

class PingPangCoach extends Coach implements English{
	public PingPangCoach(){};
	public PingPangCoach(String name, int age){
		super(name, age);
	}
	@Override
	public void speakEnglish(){
		System.out.println("乒乓球教练在说英语");
	}
	@Override
	public void teach(){
		System.out.println("乒乓球教练在教打乒乓球");
	}
}

class BasketballSporter extends Sporter{
	public BasketballSporter(){};
	public BasketballSporter(String name, int age){
		super(name,age);
	}
	@Override
	public void study(){
		System.out.println("篮球运动员在学习打篮球");
	}
}

class BasketballCoach extends Coach{
	public BasketballCoach(){};
	public BasketballCoach(String name, int age){
		super(name,age);
	}
	@Override
	public void teach(){
		System.out.println("篮球教练正在教打篮球");
	}
}

public class Test {
	public static void main(String[] args){
		PingPangSporter ssp = new PingPangSporter("张三",23);
		System.out.println(ssp.getName());
		ssp.study();
		ssp.speakEnglish();
		PingPangCoach ssc = new PingPangCoach("李四",23);
		System.out.println(ssc.getName());
		ssc.teach();
		ssc.speakEnglish();
	}
}