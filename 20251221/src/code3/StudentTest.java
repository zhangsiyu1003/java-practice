package code3;

class Student{
    private String name;
    private int age;
    private String hometown;
    public Student(){}
    public Student(String name, int age, String hometown){
        this.name = name;
        this.age = age < 0 ? 0 : age;
        this.hometown = hometown;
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
        this.age = age < 0 ? 0 : age;
    }
    public String getHometown(){
        return hometown;
    }
    public void setHometown(String hometown){
        this.hometown = hometown;
    }
    public void introduce(){
        System.out.printf("大家好，我叫%s，今年%d岁，籍贯%s%n",name,age,hometown);
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student("张三", 19, "北京");
        Student s2 = new Student("李四", 20, "上海");
        Student s3 = new Student("王五", -21, "深圳");
        System.out.println("===三位同学的自我介绍===");
        s1.introduce();
        s2.introduce();
        s3.introduce();
    }
}
