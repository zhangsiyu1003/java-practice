package code2;

import java.util.Scanner;

public class calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("请输入第一个数字：");
            double num1 = sc.nextDouble();
            System.out.println("请输入第二个数字：");
            double num2 = sc.nextDouble();
            System.out.println("请输入运算符（支持+、-、*、/）：");
            sc.nextLine();
            String operator = sc.nextLine().trim();
            boolean flag = true;
            double result = 0.0;
            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        flag = false;
                        System.out.println("错误！除数不能为0！");
                        return;
                    }
                    result = num1 / num2;
                    break;
                default:
                    System.out.println("输入的运算符不合法！仅支持+、-、*、/");
            }
            if (flag) {
                System.out.printf("运算结果：%.2f%s%.2f=%.2f\n", num1, operator, num2, result);
            }
        }catch(Exception e){
            System.out.println("错误！输入的数字不合法！仅支持整数和小数");
        }finally{
            sc.close();
        }
    }
}
