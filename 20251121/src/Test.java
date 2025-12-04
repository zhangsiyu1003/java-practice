public class Test {
    public static void main(String[] args){
        int max = 2025;
        int count = 0;
        for(long i = 1; i <= max; i++){
            long num = i*i*i;
            if(num%10==3){
                count ++;
            }
        }
        System.out.println(count);
    }
}