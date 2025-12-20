package code4;

class Student{
    private String id;
    private String name;
    private int age;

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
    public void setName(String name){
        this.name = name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }

    public String toString(){
        return "学号：" + id + "，姓名：" + name + "，年龄";
    }
}

public class StudentTest {
    public static void main(String[] args){
        Student[] students = new Student[3];
        students[0] = new Student("heima001","张三",20);
        students[1] = new Student("heima002","李四",21);
        students[2] = new Student("heima003","王五",22);

        Student newStudent = new Student("heima004","赵六",23);
        if(isIdUnique(students,newStudent.getId())){
            Student[] newStudents = new Student[students.length + 1];
            System.arraycopy(students,0,newStudents,0,students.length);
            newStudents[students.length] = newStudent;
            students = newStudents;
            System.out.println("添加成功！新学生信息：" + newStudent);
        }else{
            System.out.println("添加失败！学号" + newStudent.getId() + "已存在。");
        }

        System.out.println("\n===添加后所有学生信息===");
        printStudents(students);

        String deleteId = "heima003";
        int deleteIndex = -1;
        for(int i = 0; i < students.length; i++){
            if(students[i].getId().equals(deleteId)){
                deleteIndex = i;
            }
        }
        if(deleteIndex != -1){
            Student[] updateStudents = new Student[students.length - 1];
            for(int i = 0, j = 0; i < students.length; i++){
                if(i != deleteIndex){
                    updateStudents[j++] = students[i];
                }
            }
            students = updateStudents;
            System.out.println("删除成功！已删除学号" + deleteId + "的学生");
        }else{
            System.out.println("删除失败！未找到学号为" + deleteId + "的学生");
        }

        System.out.println("\n===删除后所有学生信息===");
        printStudents(students);

        String targetId = "heima002";
        boolean found = false;
        for(Student s : students){
            if(s.getId().equals(targetId)){
                s.setAge(s.getAge()+1);
                found = true;
                System.out.println("修改成功！学号" + targetId + "的学生年龄+1");
                break;
            }
        }
        if(!found){
            System.out.println("查询失败！未找到学号为" + targetId + "的学生");
        }

        System.out.println("\n===最终所有学生信息===");
        printStudents(students);
    }

    public static boolean isIdUnique(Student[] students, String id){
        for(Student s : students){
            if(s.getId().equals(id)){
                return false;
            }
        }
        return true;
    }

    public static void printStudents(Student[] students){
        for(Student s : students){
            System.out.println(s.toString());
        }
    }
}