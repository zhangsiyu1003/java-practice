package Java20250918;

public class cloze2 {
	public static void main(String[] args) {
		int x = 10,y = 20,z = 30;
		if(x < y){
			z = x;
			x = y;
			y = z;
		}
		System.out.println(x + " " + y + " " + z); // 20 10 10
	}

}
