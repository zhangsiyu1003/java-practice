package code2;

import java.security.cert.Extension;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.print("请输入第一个数字：");
            double num1 = sc.nextDouble();
            System.out.print("请输入第二个数字：");
            double num2 = sc.nextDouble();
            sc.nextLine(); // 清除缓冲区的换行符，避免后续nextLine()读取空值
            System.out.print("请输入运算符（支持+、-、*、/）：");
            String operator = sc.nextLine().trim(); // trim去除输入前后的空格
            double result = 0.0;
            boolean isValidOperator = true;
            switch(operator){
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
                    if(num2 == 0){
                        System.out.println("错误，除数不能为0！");
                        return; // 结束程序
                    }
                    result = num1 / num2;
                    break;
                default:
                    isValidOperator = false;
                    System.out.println("错误：输入的运算符不合法！仅支持+、-、*、/");
            }
            if(isValidOperator){
                System.out.printf("计算结果：%.2f%s%.2f = %.2f%n",num1,operator,num2,result);
            }
        }catch(Exception e){
            System.out.println("错误：输入的数字格式不合法！请输入正确的数字（整数或小数）。");
        }finally{
            sc.close();
        }
    }
}
