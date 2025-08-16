
public class IfElseIfSample {

    public static void main(String[] args) {
        int score = 40;//成績

        if (score == 100) {
            System.out.println("満点です！ご褒美を上げます");
        }else if ( score >=80) {
            System.out.println("よくできました");
        }else {
            System.out.println("赤点です。補講を行います");
        }

    }

}
