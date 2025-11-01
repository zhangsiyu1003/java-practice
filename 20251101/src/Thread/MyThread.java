package Thread;

public class MyThread extends Thread{
    @Override
    public void run(){
        for(int i = 1; i <= 5; i++){
            System.out.println("子线程输出：" + i);
        }
    }
}
