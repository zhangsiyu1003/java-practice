package Java20250918;

public class cloze3 {
	public static void main(String[] args) {
		int a = 20,b = 10,t;
		if(a > b){ //第一个空
			t = a;
			a = b;
			b = t; // 第二个空
		}
		System.out.println(a + " " + b); // 10 20
	}
}
