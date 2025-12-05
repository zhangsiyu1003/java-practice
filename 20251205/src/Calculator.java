import java.util.Scanner;

public class Calculator {
    double x,y;
    char o;

    Calculator(double x,double y,char o){
        this.x = x;
        this.y = y;
        this.o = o;
    }

    public void add(){
        System.out.println(x + "+" + y + "=" + (x+y));
    }

    public void sub(){
        System.out.println(x + "-" + y + "=" + (x-y));
    }

    public void mul(){
        System.out.println(x + "*" + y + "=" + (x*y));
    }

    public void div(){
        System.out.println(x + "/" + y + "=" + (x/y));
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double x, y;
        char o;
        try{
            System.out.print("请输入第一个操作数x：");
            x = sc.nextDouble();
            System.out.print("请输入第二个操作数y：");
            y = sc.nextDouble();
            System.out.print("请输入运算符o：");
            o = sc.next().charAt(0);
            Calculator c = new Calculator(x,y,o);
            if(c.o == '+'){
                c.add();
            }else if(c.o == '-'){
                c.sub();
            }else if(c.o == '*'){
                c.mul();
            }else if(c.o == '/'){
                c.div();
            }else{
                System.out.println("输入的运算符无效，请重试……");
            }
        }catch (Exception e) {
            System.out.println(e.toString());
        }
    }
}