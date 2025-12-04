package ch4;

public class Student {
	String sNo;
	String sName;
	String sSex;
	int sAge;
	double sJava;
	
	public Student(String sNo, String sName, String sSex, int sAge, double sJava){
		this.sNo = sNo;
		this.sName = sName;
		this.sSex = sSex;
		this.sAge = sAge;
		this.sJava = sJava;
	}
	
	public String getNo(){
		return this.sNo;
	}
	
	public String getName(){
		return this.sName;
	}
	
	public String getSex(){
		return this.sSex;
	}
	
	public int getAge(){
		return this.sAge;
	}
	
	public double getJava(){
		return this.sJava;
	}
}
