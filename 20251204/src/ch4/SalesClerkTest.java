package ch4;

import java.util.Scanner;

class SalesClerk {
	public void recomment(String bookName){
		System.out.println("ÍÆ¼ö:¡¶" + bookName + "¡·");
	}
}

public class SalesClerkTest {
	public static void main(String[] args){
		SalesClerk s = new SalesClerk();
		Scanner sc = new Scanner(System.in);
		String bookName = sc.next();
		s.recomment(bookName);
	}
}
