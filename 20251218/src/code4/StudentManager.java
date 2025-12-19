package code4;

public class StudentManager {
    public static void main(String[] args){
        //初始化长度为3的学生数组，存入三个初始学生对象
        Student[] students = new Student[3];
        students[0] = new Student("heima001","张三",20);
        students[1] = new Student("heima002","李四",21);
        students[2] = new Student("heima003","王五",22);
        //添加新学生(判断学号是否唯一)--要求1
        Student newStudent = new Student("heima004","赵六",23);
        if(isIdUnique(students,newStudent.getId())){
            Student[] newStudents = new Student[students.length + 1];
            // arraycopy库函数，数组拷贝
            System.arraycopy(students,0,newStudents,0,students.length);
            newStudents[newStudents.length - 1] = newStudent;
            students = newStudents;
            System.out.println("添加成功！新学生信息：" + newStudent);
        }else{
            System.out.println("添加失败！学号" + newStudent.getId() + "已存在。");
        }
        // 添加后遍历所有学生 -- 要求2
        System.out.println("\n====添加后所有学生的信息====");
        printStudents(students);
        // 按学号删除学生 -- 要求3
        String deleteId = "heima003";
        int deleteIndex = -1; //记录要删除的索引，默认-1（未找到）
        for(int i = 0; i < students.length; i++){
            if(students[i].getId().equals(deleteId)){
                deleteIndex = i;
                break;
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
            System.out.println("\n删除成功！已删除学号为" + deleteId + "的学生。");
        }else{
            System.out.println("\n删除失败！未找到学号为" + deleteId + "的学生。");
        }
        // 删除后遍历所有学生 -- 要求4
        System.out.println("\n====删除后所有学生信息====");
        printStudents(students);
        // 查询id为heima002的学生，年龄+1 -- 要求5
        // target目标
        String targetId = "heima002";
        boolean found = false;
        for(Student s : students){
            if(s.getId().equals(targetId)){
                s.setAge(s.getAge()+1);
                found = true;
                System.out.println("\n修改成功！学号" + targetId + "的学生年龄+1，当前年龄" + s.getAge());
                break;
            }
        }
        if(!found){
            System.out.println("\n查询失败！未找到学号为" + targetId + "的学生。");
        }
        // 最终遍历（验证年龄修改结果）
        System.out.println("\n====最终所有学生信息====");
        printStudents(students);
    }

    // 检验学号是否唯一
    private static boolean isIdUnique(Student[] students, String id){
        //遍历students数组，若学号与新学生的学号相同则返回false，遍历结束说明全部不相同，返回true
        for(Student s : students){
            if(s != null && s.getId().equals(id)){
                return false;
            }
        }
        return true;
    }

    // 遍历打印所有学生信息
    private static void printStudents(Student[] students){
        for(Student s : students){
            System.out.println(s.toString());
        }
    }
}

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

    public String toString() {
        return "学号：" + id + "，姓名：" + name + "，年龄：" + age;
    }
}
