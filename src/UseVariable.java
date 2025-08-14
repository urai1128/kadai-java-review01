
public class UseVariable {

    public static void main(String[] args) {
        // 1日の秒数　＝　２４時間　＊　６０分　＊　６０秒
        int hourPerday = 24;
        int minutesPerHour = 60;
        int secondsPerMinutes = 60;
        int secondsPerday = hourPerday * minutesPerHour * secondsPerMinutes;

        System.out.println(secondsPerday);


    }

}
