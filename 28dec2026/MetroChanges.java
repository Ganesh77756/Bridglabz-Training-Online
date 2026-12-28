import java.util.Scanner;

public class MetroChanges {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      int paid = input.nextInt();
      int fare = input.nextInt();

      int change = paid - fare;
      System.out.println("Change Owed will be (in rs) " + change);

      int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
      int remaining = change;
      StringBuilder output = new StringBuilder();

      for (int note : denominations) {
         int count = remaining / note;
         if (count > 0) {
            if (output.length() > 0) {
               output.append(" | ");
            }
            output.append(note).append("x").append(count);
         }
         remaining %= note;
      }

      System.out.println(output.toString());

      input.close();
   }
}