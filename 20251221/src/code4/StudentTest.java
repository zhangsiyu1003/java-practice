package code4;

public class StudentTest {
    public static void main(String[] args){
        Student[] students = new Student[3];
        students[0] = new Student("heima001","张三",20);
        students[1] = new Student("heima002","李四",21);
        students[2] = new Student("heima003","王五",22);
        Student newStudent = new Student("heima004","赵六",23);
        if(isIdOnly(students,newStudent.getId())){
            Student[] newStudents = new Student[students.length + 1];
            for(int i = 0; i < students.length; i++){
                newStudents[i] = students[i];
            }
            newStudents[students.length] = newStudent;
            System.out.println("添加成功！新学生信息：" + newStudent);
            students = newStudents;
        }else{
            System.out.println("添加失败！学号为" + newStudent.getId() + "已存在!");
        }

        System.out.println("\n===添加后全部学生信息===");
        printStudents(students);

        String deleteId = "heima003";
        int deleteIndex = -1;
        for(int i = 0; i < students.length; i++ ){
            if(students[i].getId().equals(deleteId)){
                deleteIndex = i;
                break;
            }
        }
        if(deleteIndex != -1){
            Student[] updateStudents = new Student[students.length-1];
            for(int i = 0, j = 0; i < students.length; i++){
                if(deleteIndex != i){
                    updateStudents[j++] = students[i];
                }
            }
            students = updateStudents;
        }

        System.out.println("\n===删除后全部学生信息===");
        printStudents(students);

        String findId = "heima002";
        boolean found = false;
        for(Student s : students){
            if(s.getId().equals(findId)){
                s.setAge(s.getAge() + 1);
                found = true;
                break;
            }
        }
        if(found){
            System.out.println("查询成功！学号为" + findId + "的学生年龄+1");
        }else{
            System.out.println("查询失败！学号为" + findId + "的学生不存在");
        }

        System.out.println("\n===最终全部学生信息===");
        printStudents(students);
    }

    public static boolean isIdOnly(Student[] students, String id){
        for(Student s : students){
            if(s.getId().equals(id)){
                return false;
            }
        }
        return true;
    }

    public static void printStudents(Student[] students){
        for(Student s : students){
            System.out.println(s);
        }
    }
}

class Student{
    private String id;
    private String name;
    private int age;
    public Student(){}
    public Student(String id, String name, int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }
    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String Name){
        this.name = name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }
    @Override
    public String toString(){
        return "学号：" + id + "，姓名：" + name + "，年龄：" + age;
    }
}