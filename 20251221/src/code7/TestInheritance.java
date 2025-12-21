package code7;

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
    public void setName(){
        this.name = name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(){
        this.age = age;
    }
    public abstract void showInfo();
    public abstract void activity();
}

class Student extends Person{
    private String studentId;
    private String major;
    public Student(){}
    public Student(String name, int age, String studentId, String major){
        super(name, age);
        this.studentId = studentId;
        this.major = major;
    }
    public String getStudentId(){
        return studentId;
    }
    public void setStudentId(String studentId){
        this.studentId = studentId;
    }
    public String getMajor(){
        return major;
    }
    public void setMajor(String major){
        this.major = major;
    }
    @Override
    public void showInfo(){
        System.out.println("姓名：" + this.getName() + "，年龄：" + this.getAge() + "，学号：" + this.getStudentId() + "，专业" + this.getMajor());
    }
    @Override
    public void activity(){
        System.out.println("学生的日常：上课吃饭学习");
    }
    public void study(){
        System.out.println("学号为：" + this.getStudentId() + "的学生正在认真学习" + this.getMajor() + "课程");
    }
}

class Teacher extends Person{
    private String workId;
    private String subject;
    public Teacher(){}
    public Teacher(String name, int age, String workId, String subject){
        super(name, age);
        this.workId = workId;
        this.subject = subject;
    }
    @Override
    public void showInfo(){
        System.out.println("姓名：" + this.getName() + "，年龄" + this.getAge() + "，工号：" + workId + "，科目：");
    }
    @Override
    public void activity(){
        System.out.println("老师的日常：备课上课");
    }
    public void teach(){
        System.out.println("老师正在教" + this.subject);
    }
}

public class TestInheritance {
    public static void main(String[] args){
        Student s1 = new Student("张三",19,"stu001","计算机科学与技术");
        Teacher t1 = new Teacher("李四",30,"tea001","数据结构");
        s1.showInfo();
        s1.activity();
        s1.study();
        t1.showInfo();
        t1.activity();
        t1.teach();
        Person p1 = new Student("王五",20,"stu002","软件工程");
        Person p2 = new Teacher("赵六",35,"tea002","java");
        p1.showInfo();
        p1.activity();
        p2.showInfo();
        p2.activity();
    }
}
