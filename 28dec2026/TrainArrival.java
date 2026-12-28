import java.util.Scanner;

public class TrainArrival {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      int hour = input.nextInt();
      int minute = input.nextInt();
      int duration = input.nextInt();

      int total = (hour * 60 + minute) + duration;
      int daysAhead = total / 1440;
      int remaining = total % 1440;

      int arrivalHour = remaining / 60;
      int arrivalMinute = remaining % 60;

      System.out.printf("Arrival Time: %02d:%02d (+%d day)", arrivalHour, arrivalMinute, daysAhead);

      input.close();
   }
}