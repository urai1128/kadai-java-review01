
public class SevenNumber {

    public static void main(String[] args) {
        //iの値が1から100までの間処理を繰り返す
        for (int i = 1; i < 101; i++) {
            //iの値が7で割り切れるとき　//7がつく数字と時
            if (i % 7 == 0 || i %10 == 7 || i/10 == 7) {
                //clap!と表示
                
                System.out.println("clap!");
            } else {
                System.out.println(i);


            }
        }


    }

}
