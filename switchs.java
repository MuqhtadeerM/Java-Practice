package math;

public class switchs {
    public static void main(String args[]) {
        // when we have lot of cases statements we need to solve the we use switch case to avoid the lot of if else statements

        int n = 9;
        switch(n) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("wed");
                break;
            case 4:
                System.out.println("thursday");
                break;
            case 6:
                System.out.println("friday");
                break;
            case 7:
                System.out.println("sat");
                break;
            case 8:
                System.out.println("sun");
                break;
          
            default:
                System.out.println("Invalid");


        }
    }
}
