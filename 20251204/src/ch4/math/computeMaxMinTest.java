package ch4.math;

import ch4.Student;
import java.util.ArrayList;

class computeMaxMin {
	
	ArrayList<Double> scores = new ArrayList<Double>();
	
	public computeMaxMin(ArrayList<Student> list){
		for(Student s : list){
			this.scores.add(s.getJava());
		}
		System.out.println(scores);
	}
	
	public void Max(){
		double max = scores.get(0);
		for(double score:this.scores){
			if(score > max){
				max = score;
			}
		}
		System.out.println("最高分：" + max);
	}
	
	public void Min(){
		double min = scores.get(0);
		for(double score:this.scores){
			if(score < min){
				min = score;
			}
		}
		System.out.println("最高分：" + min);
	}
}


public class computeMaxMinTest {
	public static void main(String[] args){
		ArrayList<Student> students = new ArrayList<Student>();
		
		Student s1 = new Student("01","学生1","女",19,88);
		students.add(s1);
		
		Student s2 = new Student("02","学生2","女",19,55);
		students.add(s2);
		
		Student s3 = new Student("03","学生3","女",19,99);
		students.add(s3);
		
		Student s4 = new Student("01","学生4","男",19,77);
		students.add(s4);
		
		Student s5 = new Student("05","学生5","男",19,66);
		students.add(s5);
		
		computeMaxMin cmm = new computeMaxMin(students);
		
		cmm.Max();
		cmm.Min();
	}
}
