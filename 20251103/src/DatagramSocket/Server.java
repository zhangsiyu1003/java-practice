package DatagramSocket;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Server {
    public static void main(String[] args) throws Exception {
        // 1.创建DatagramSocket对象（服务端对象）
        DatagramSocket socket = new DatagramSocket(6666);
        // 2.创建DatagramPacket对象接受数据（数据包对象）
        byte[] buffer = new byte[1024 * 64];
        DatagramPacket packet = new DatagramPacket(buffer,buffer.length);
        // 3.使用DatagramSocket对象的receive方法，传入DatagramPacket对象
        socket.receive(packet);
        int len = packet.getLength();
        String rs = new String(buffer,0,len);
        System.out.println(rs);
        // 4.释放资源
        socket.close();
    }
}
