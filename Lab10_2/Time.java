package Lab10_2;
import java.util.Date;

public class Time {
    public static String convertMillis(long millis) {
        long totalSeconds = millis / 1000;
        long currentSecond = totalSeconds % 60;

        long totalMinutes = totalSeconds / 60;
        long currentMinute = totalMinutes % 60;

        long totalHours = totalMinutes / 60;
        long currentHour = (totalHours % 24);

        //(GMT+7)
        currentHour = (currentHour + 7) % 24;

        return currentHour + ":" + currentMinute + ":" + currentSecond;
    }

    public static void main(String[] args) {
        Date now = new Date();
        System.out.println("\nCurrent date and time: " + now);
        
        String time = convertMillis(System.currentTimeMillis());
        System.out.println("\nCurrent time (h:m:s): " + time);
    }
}
