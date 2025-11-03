package DatagramSocket;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client {
    public static void main(String[] args) throws Exception {
        // 1.创建DatagramSocket对象（客户端对象）
        DatagramSocket socket = new DatagramSocket();
        // 2.创建DatagramPacket对象封装需要发送的数据（数据包对象）
        byte[] bytes = "好想学数据结构好想学c++".getBytes();
        DatagramPacket packet = new DatagramPacket(bytes,bytes.length,
                InetAddress.getLocalHost(),6666);
        // 3.使用DatagramSocket对象的send方法，传入DatagramPacket对象
        socket.send(packet);
        System.out.println("客户端数据发送完毕^^");
        // 4.释放资源
        socket.close();
    }
}
