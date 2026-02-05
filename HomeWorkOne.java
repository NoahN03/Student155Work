import java.util.Scanner;

public class HomeWorkOne {
        public static void main(String[] args) {
//            Scanner input = new Scanner(System.in);
//            System.out.print("Enter the diameter of your pizza: ");
//            double D = input.nextDouble();
//
//            double R = D/2;
//            double area = Math.PI * Math.pow(R, 2);
//
//            System.out.print("Enter how many slices you would want: ");
//            double numSlices = input.nextDouble();
//
//
//            double sliceArea = area/numSlices;
//
//            System.out.println("The area of each pizza slice is " + sliceArea);




//            String letterGrade = "F";
//            int grade = 95;  //Note this must work for all values of grade
//            if (grade >= 90) {letterGrade = "A";}
//            else if (grade >= 80) {letterGrade = "B";}
//            else if (grade >= 70) {letterGrade = "C";}
//            else if (grade >= 60) {letterGrade = "D";}
//            else {
//                letterGrade = "F";
//             }
//            System.out.println(letterGrade);
//
//            Scanner input = new Scanner(System.in);
//            System.out.print("Enter the tempeture outside: ");
//            double T = input.nextDouble();
//
//            if (T < 30 ){
//                double diff = 30 - T;
//                System.out.println("COLD!!! " + diff);
//            }
//            else{
//                System.out.println("Not bad");
//            }

//            Scanner input = new Scanner(System.in);
//            int x = 0;
//            do {
//                System.out.print("Enter your letter grade: ");
//                String grade = input.next();
//                grade = grade.toUpperCase();
//
//                switch (grade) {
//                    case "A":
//                        System.out.println("4");
//                        x=1;
//                        break;
//                    case "B":
//                        System.out.println("3");
//                        x=1;
//                        break;
//                    case "C":
//                        System.out.println("2");
//                        x=1;
//                        break;
//                    case "D":
//                        System.out.println("1");
//                        x=1;
//                        break;
//                    case "F":
//                        System.out.println("0");
//                        x=1;
//                        break;
//                    default:
//                        System.out.println("Invalid letter grade!");
//                }
//            }while(x == 0);
//            System.out.println("Celsius" +" | "+ "Fahrenheit");
//            for(int index= 0; index <= 100; index += 10 ){
//                double TempInC = index;
//                double TempInF = TempInC * 9/5 +32;
//                System.out.println(TempInC +" | "+ TempInF);
//            }
//            Scanner input = new Scanner(System.in);
//
//            int sum = 0;
//            String word = "";
//
//
//            while (true) {
//                System.out.println("Enter words (type STOP to finish):");
//                word = input.next();
//
//                if (word.toUpperCase().equals("STOP")) {
//                    break;
//                }
//
//                sum = sum + word.length();
//            }
//
//            System.out.println("Total length of all words: " + sum);
                int b = 1;
                int a = 3;
                b = (a == b++) ? b - 1 : a + 1;
            System.out.println(b);


        }






}
