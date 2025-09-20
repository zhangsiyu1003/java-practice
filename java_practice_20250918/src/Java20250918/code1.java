package Java20250918;

import java.util.Scanner;
public class code1 {
	public static void main(String[] args) {
		int a = 0,b = 0,c = 0;
		Scanner scan = new Scanner(System.in);
		a = scan.nextInt();
		b = scan.nextInt();
		c = scan.nextInt();
		if(a+b<c||a+c<b||b+c<a||a<0||b<0||c<0){
			System.out.println("输入的边长无法构成三角形！");
		}
		else{
			double S = (a + b + c) * 0.5;
			double area  = Math.sqrt(S * (S - a) * (S - b) * (S - c));
			System.out.println(area);
		}
	}
}