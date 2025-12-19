package code1;

import java.util.Random;

public class verificationCodeGenerator {
    public static String generateCode(){
        StringBuilder letterPool = new StringBuilder();
        for(char c = 'a'; c <= 'z'; c++){
            letterPool.append(c);
        }
        for(char c = 'A'; c <= 'Z'; c++){
            letterPool.append(c);
        }
        String numberPool = "0123456789";
        StringBuilder code = new StringBuilder();
        Random r = new Random();
        for(int i = 0; i < 4; i++){
            int letterIndex = r.nextInt(letterPool.length());
            code.append(letterPool.charAt(letterIndex));
        }
        int numberIndex = r.nextInt(numberPool.length());
        code.append(numberPool.charAt(numberIndex));
        return code.toString();
    }
    public static void main(String[] args){
        System.out.println("随机生成的5位验证码（前四位字母，最后一位数字）：");
        for(int i = 0; i < 5; i++){
            String verificationCode = generateCode();
            System.out.printf("第%d个：%s%n",i+1,verificationCode);
        }
    }
}