package Java20250918;

public class choice3 {
	public static void main(String[] args) {
		int k = 0;
		int count = 0; // 定义一个count用来记录循环次数
		while(k<10){
			count += 1; // 每次循环count+1
			System.out.println(count); // 输出循环次数，可以看到该循环为死循环
			if (k < 1)
				continue;
			if (k == 5)
				break;
			k += 1;
		}
	}
}
