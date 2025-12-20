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
    public void setName(){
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
        super(name,age);
    }
    public abstract void study();
}

abstract class Coach extends Person{
    public Coach(){}
    public Coach(String name, int age){
        super(name,age);
    }
    public abstract void teach();
}

interface English{
    public abstract void speakEnglish();
}

class PPSporter extends Sporter implements English{
    public PPSporter(){}
    public PPSporter(String name, int age){
        super(name,age);
    }
    @Override
    public void study(){
        System.out.println("乒乓球运动员正在学习打乒乓球");
    }
    @Override
    public void speakEnglish(){
        System.out.println("乒乓球运动员正在说英语");
    }
}

class PPCoach extends Coach implements English{
    PPCoach(){}
    PPCoach(String name, int age){
        super(name, age);
    }
    @Override
    public void teach(){
        System.out.println("乒乓球教练正在教打乒乓球");
    }
    @Override
    public void speakEnglish(){
        System.out.println("乒乓球教练正在说英语");
    }
}

class BBSport extends Sporter{
    BBSport(){}
    BBSport(String name, int age){
        super(name, age);
    }
    @Override
    public void study(){
        System.out.println("篮球运动员正在学习打篮球");
    }
}

class BBCoach extends Coach{
    BBCoach(){}
    BBCoach(String name, int age){
        super(name, age);
    }
    @Override
    public void teach(){
        System.out.println("篮球教练正在教打篮球");
    }
}

public class Test {
    public static void main(String[] args){
        PPSporter pps = new PPSporter("张三",23);
        System.out.println(pps.getName());
        pps.study();
        pps.speakEnglish();
        PPCoach ppc = new PPCoach("李四",23);
        System.out.println(ppc.getName());
        ppc.teach();
        ppc.speakEnglish();
    }
}
