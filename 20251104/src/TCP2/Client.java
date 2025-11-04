package TCP2;

import java.io.DataOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {
        // 1.创建Socket对象，并同时请求与服务端程序的连接
        Socket socket = new Socket("127.0.0.1",8888);
        // 2.从socket通信管道中得到一个字节输出流，用来发数据给服务端程序
        OutputStream os = socket.getOutputStream();
        // 3.把低级的字节输出流包装成数据输出流
        DataOutputStream dos = new DataOutputStream(os);
        // 4.写数据
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("说话(输入exit退出):");
            String msg = sc.nextLine();
            if(msg.equals("exit")){
                System.out.println("已退出，欢迎下次再来");
                dos.close();
                socket.close();
                break;
            }
            dos.writeUTF(msg);
            dos.flush();//刷新
            System.out.println("消息已发出^^");
            System.out.println("--------------------");
        }

    }
}
