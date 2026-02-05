public class HomeWorkTwo {

    public static int div(int num){
        int evenlyDiv = 0;
        int index = 0;

        while(index<100){
            ++index;
            if((num % index) == 0){
                ++evenlyDiv;
            }

        }





        return evenlyDiv;
    }


    static void main() {
        System.out.println(div(100));
        System.out.println(div(60));
        System.out.println(div(37));
    }
}
