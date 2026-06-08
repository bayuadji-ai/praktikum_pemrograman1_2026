package pertemuan4;

public class LatihanFor6 {
    public static void main(String[] args) {
        
        int i = 1;
        int sum = 0;
        int n = 10;
        
        // for loop
        for ( ; i <= n; ++i) {
            // body inside for loop
            sum = sum + i;    // sum = sum + i
        }
        
        System.out.println("Sum = " + sum);
    }
}
