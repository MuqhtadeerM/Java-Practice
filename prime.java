package math;

public class prime {
    public static void main(String args[]) {

        int n = 6;
        int result = 0;

        // This is Normal procedure 
        // if (n%2==0)
        //     result = 10;
        // else
        //     result = 29;
        // System.out.println(result);

        // we can use ternary operator also in some examples
        result = n % 2 == 0 ? 10 : 20;
        System.out.println(result);

    }
}
