package Java20250918;

public class cloze4 {
	public static void main(String[] args) {
		int i = 1,j = 3,k = 5;
		while(i != 0){
			if(i % j == 0){
				if(i % k == 0){
					System.out.println(i);
					break;
				}
			}
			i = i + 1;
		}
	}
}
// 15
