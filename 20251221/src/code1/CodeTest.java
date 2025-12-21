package code1;

import java.util.Random;

public class CodeTest {
    public static String createCode(){
        StringBuilder letterPool = new StringBuilder();
        for(char c = 'a'; c <= 'z'; c++){
            letterPool.append(c);
        }
        for(char c = 'A'; c <= 'Z'; c++){
            letterPool.append(c);
        }
        String numberPool = "0123456789";

        Random r = new Random();
        StringBuilder code = new StringBuilder();
        int letterIndex = 0;
        for(int i = 0; i < 4; i++){
            letterIndex = r.nextInt(letterPool.length());
            code.append(letterPool.charAt(letterIndex));
        }
        int numberIndex = r.nextInt(numberPool.length());
        code.append(numberPool.charAt(numberIndex));
        return code.toString();
    }
    public static void main(String[] args){
        System.out.println("随机生成的5位验证码（前4位字母，最后一位数字）：");
        for(int i = 0; i < 5; i++){
            String code = createCode();
            System.out.printf("第%d个：%s%n",i+1,code);
        }
    }
}
