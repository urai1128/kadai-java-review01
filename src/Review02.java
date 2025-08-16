
public class Review02 {

    public static void main(String[] args) {
        // iの値を１～１００まで繰り返す
        for (int i = 1; i <= 100; i++) {
             //3で割り切れ　かつ　5で割り切れる時
            if( i % 3 == 0 && i % 5 == 0) {
                // FizzBuzzと表示
                System.out.println("FizzBuzz");
              //3で割り切れるとき
            } else if ( i % 3 == 0) {
              //Fizzと表示
                System.out.println("Fizz");
            } else if ( i% 5 == 0) {
              //Buzzと表示
                System.out.println("Buzz");
            } else  {
                System.out.println(i);
            }
        }


    }

}
