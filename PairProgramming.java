import java.util.Scanner;

public class PairProgramming {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double input1 = input.nextDouble();

        System.out.print("Enter another number: ");
        double input2 = input.nextDouble();

        System.out.print("Enter a third number: ");
        double input3 = input.nextDouble();

        if (input1 <= input2 && input2 < input3){
            System.out.println("Increasing");
        }
        else if (input1 > input2 && input2 >= input3){
            System.out.println("Decreasing");
        }
        else{
            System.out.println("Neither");
        }

    }
}
