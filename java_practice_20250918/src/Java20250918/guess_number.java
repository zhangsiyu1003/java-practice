package Java20250918;
// 猜数字（随机数）
import java.util.Scanner;
import java.util.Random; // 导入Random类
public class guess_number {
	public static void main(String[] args) {
		Random rand = new Random(); // 创建rand变量用来接收随机数
		int num = rand.nextInt(100)+1; // 生成1-100的随机数
		int count = 0;
		Scanner scan = new Scanner(System.in);
		while(true){
			count += 1;
			System.out.print("请输入一个整数n(1<n<100):");
			int n = scan.nextInt();
			if(n>num){
				System.out.println("数字大了");
				continue;
			}
			else if(n<num){
				System.out.println("数字小了");
				continue;
			}
			else{
				System.out.println("恭喜你，猜对了！");
				System.out.println("您一共猜了"+count+"次。");
				break;
			}
		}
		scan.close();
	}

}
