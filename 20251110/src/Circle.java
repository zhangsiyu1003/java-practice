import java.util.Scanner;
public class Circle{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入圆的半径：");
        int r = sc.nextInt();
        System.out.println("圆的面积为：" + r * r * 3.14);

    }
  }