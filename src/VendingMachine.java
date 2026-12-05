
import java.util.Scanner;

public class VendingMachine {
    public static void main() {

        Scanner in = new Scanner(System.in);

        System.out.println("PICK A BUTTON ; 1,2,3,4,5: ");
        int number = in.nextInt();

        switch (number) {

            case 1:
                System.out.println("You picked Tea, that will cost you $1.50");
                break;

            case 2:
                System.out.println("You picked Coffee, that will cost you $2");
                break;

            case 3:
                System.out.println("You picked juice, that will cost you $1.80");
                break;

            case 4:
                System.out.println("You picked water, that will cost you $1");

            case 5:
                System.out.println("You Picked water, that will cost you $1");

            default:
                System.out.println("Invalid Input");
        }


    }


}
