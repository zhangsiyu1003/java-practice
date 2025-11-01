package Thread;

public class ThreadTest1 {
    public static void main(String[] args){
        Thread t = new MyThread();
//        for(int i = 0; i < 5; i++){
//            System.out.println("主线程输出：" + i);
//        }
        // 1.主线程放在子线程之前,会导致主线程代码运行结束后再启动子线程
        // t.run();
        // 2.启动线程必须调用start方法，而不是调用run方法；否则会导致run方法运行结束后再运行主线程
        t.start();
        for(int i = 0; i < 5; i++){
            System.out.println("主线程输出：" + i);
        }
    }
}
