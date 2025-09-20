package Java20250918;

public class choice6 {
	public static void main(String[] args) {
		int a = 10;
		int t = 0;
		int count = 0; // 定义count记录循环次数
		do{
			t = a++;
			count++; // 每次循环count+1
		}while (t <= 5);
		System.out.println(count); // 输出循环次数，1
	}
}
