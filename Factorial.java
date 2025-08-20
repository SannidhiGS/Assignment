public class Factorial {
    public static void main(String[] args) {
        int num = 5;

        
        int factLoop = 1;
        for (int i = 1; i <= num; i++) {
            factLoop *= i;
        }
        System.out.println("Factorial using loop: " + factLoop);

       
        int factRec = factorial(num);
        System.out.println("Factorial using recursion: " + factRec);
    }

    static int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;
        return n * factorial(n - 1);
    }
}
