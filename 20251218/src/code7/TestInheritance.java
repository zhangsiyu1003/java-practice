package code7;

class Person{
	String name;
	int age;
	public Person(){};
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
	public void showInfo(){
		System.out.println("姓名：" + name + "年龄：" + age + "岁");
	}
	public void dailyActivity(){
		System.out.println(name+"正在进行日常活动...");
	}
}

class Student extends Person{
	private String studentId;
	private String major;
	public Student(){};
	public Student(String name, int age, String StudentId, String major){
		super(name,age);
		this.studentId = StudentId;
		this.major = major;
	}
	public String getStudentId(){
		return studentId;
	}
	public void setStudentId(String StudentId){
		this.studentId = StudentId;
	}
	public String getMaior(){
		return major;
	}
	public void setMajor(String major){
		this.major = major;
	}
	public void study(){
		System.out.println("学号：" + studentId + "，专业：" + "的" + getName() + "正在学习专业课课程，认证做笔记");
	}
	@Override
	public void showInfo(){
		super.showInfo();
		System.out.println("学号：" + studentId + "，专业：" + major);
	}
	@Override
	public void dailyActivity(){
		System.out.println(getName() + "的日常：早上上课，下午去图书馆自习，晚上完成作业");
	}
}

class Teacher extends Person{
	private String teacherId;
	private String subject;
	public Teacher(){};
	public Teacher(String name, int age, String teacherId, String subject){
		super(name,age);
		this.teacherId = teacherId;
		this.subject = subject;
	}
	public String getTeacherId(){
		return teacherId;
	}
	public void setTeacherId(String teacherId){
		this.teacherId = teacherId;
	}
	public String getSubject(){
		return subject;
	}
	public void setSubject(String subject){
		this.subject = subject;
	}
	public void teach(){
		System.out.println("工号：" + teacherId + "的" + getName() + "老师正在讲授《" + subject +"》课程，深入浅出地讲解");
	}
	@Override
	public void showInfo(){
		super.showInfo();
		System.out.println("工号：" + teacherId + "，授课科目：" + subject);
	}
	@Override
	public void dailyActivity(){
		System.out.println(getName() + "老师的日常：备课、上课、批改作业，解答学生疑问");
	}
}

public class TestInheritance {
	public static void main(String[] args){
		System.out.println("=== 1.测试学生对象 ===");
		Student s = new Student("张三",20,"2023001","计算机科学与技术");
		s.showInfo();
		s.dailyActivity();
		s.study();
		System.out.println();
		System.out.println("=== 2.测试教师对象 ===");
		Teacher t = new Teacher("李四",35,"T2023001","Java程序设计");
		t.showInfo();
		t.dailyActivity();
		t.teach();
		System.out.println();
		System.out.println("=== 3.测试多态 ===");
		Person p1 = new Student("王五",19,"2023002","软件工程");
		p1.showInfo();
		p1.dailyActivity();
		//p1.study(); //错误，父类不能调用子类的特有方法
		System.out.println();
		Person p2 = new Teacher("赵六",40,"T2023002","数据结构");
		p2.showInfo();
		p2.dailyActivity();
		//p2.teach(); //错误，父类不能调用子类的特有方法
	}
}