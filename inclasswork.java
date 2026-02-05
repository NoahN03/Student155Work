import java.text.DecimalFormat;

public class inclasswork {
    static void main() {
//        int x = 5;
//        int total = 0;
//
//        while(x <= 25){
//            total += x;
//            System.out.println(total);
//            ++x;
//        }
//        System.out.println(total);


//        for (double i = 99; i > 0; i /= 3) {
//            if (i %  11 == 0) {
//                System.out.println(i + " is even.");
//            }
//        }

//        double i = 99;
//
//        while (i > 0){
//            if (i %  11 == 0) {
//                System.out.println(i + " is even.");
//            }
//            i /= 3;
//        }


        int day = 1;
        double distance = 10;
        double total = 0;
        DecimalFormat formatter1 = new DecimalFormat("#00.000");
        do{

            total = distance + total;

            System.out.println("Day " + day + " distance today = " + formatter1.format(distance) + " total " + formatter1.format(total)  );

            distance = distance * 0.7;

            day += 1;

        }while(distance >= 0.1);




    }
}
