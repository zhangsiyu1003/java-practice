import java.util.Scanner;
public class Cube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入正方体的边长：");
        int a = sc.nextInt();
        System.out.println("该正方体的体积为：" + (a*a*a));
    }
  }