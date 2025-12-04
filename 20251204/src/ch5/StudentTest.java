package ch5;

class Person {
	String name;
	String sex;
	int age;
	
	public Person(String name,String sex,int age){
		this.name = name;
		this.sex = sex;
		this.age = age;
	}
	
	@Override
	public String toString(){
		return "，姓名："+this.name+"，性别："+this.sex+"，年龄："+this.age;
	}
}

class Student extends Person{

	String no;
	double scoreEn;
	double scoreMath;
	double scoreCh;
	

	public Student(String name, String sex, int age, String no, double scoreEn, double scoreMath, double scoreCh) {
		super(name, sex, age);
		this.no = no;
		this.scoreEn = scoreEn;
		this.scoreMath = scoreMath;
		this.scoreCh = scoreCh;
	}
	
	public double aver(){
		double ret = (this.scoreEn + this.scoreMath + this.scoreCh) / 3.0;
		return ret;
	}
	
	public double max(){
		double ret = this.scoreEn;
		if(this.scoreMath > ret){
			ret = this.scoreMath;
		}
		if(this.scoreCh > ret){
			ret = this.scoreCh;
		}
		return ret;
	}
	
	public double min(){
		double ret = this.scoreEn;
		if(this.scoreMath < ret){
			ret = this.scoreMath;
		}
		if(this.scoreCh < ret){
			ret = this.scoreCh;
		}
		return ret;
	}
	
	@Override
	public String toString(){
		return "姓名："+this.name+"，性别："+this.sex+"，年龄："+this.age+"，" +
				"学号："+this.no+"，平均分："+this.aver()+"，最高分："+this.max()+"，最低分："+this.min();
	}
}


public class StudentTest{
	public static void main(String[] args){
		Student s = new Student("张三","男",19,"01",87,88,95);
		System.out.println(s.toString());
	}
}