package ch4;

import java.util.Scanner;

class Encrypt {
	int data;
	public Encrypt(int data){
		int first = ((data / 1000)+5)%10;
		int second = ((data / 100 % 10)+5)%10;
		int third = ((data / 10 % 10)+5)%10;
		int fourth = ((data % 10)+5)%10;
//		System.out.println(first+" " + second + " " + third + " " + fourth);
		int temp = first; first = fourth; fourth = temp;
		temp = second; second = third; third = temp;
//		System.out.println(first+" " + second + " " + third + " " + fourth);
		int newData = first * 1000 + second * 100 + third * 10 + fourth * 1;
		this.data = newData;
	}
}

public class EncryptTest {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int data = sc.nextInt();
		Encrypt e1 = new Encrypt(data);
		System.out.println(e1.data);
	}
}
