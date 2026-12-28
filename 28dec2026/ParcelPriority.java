import java.util.Scanner;

public class ParcelPriority {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      String fragile = input.next();
      String perishable = input.next();
      String express = input.next();
      int distance = input.nextInt();

      int score = 0;
      if (fragile.equalsIgnoreCase("Yes")) score += 40;
      if (perishable.equalsIgnoreCase("Yes")) score += 50;
      if (express.equalsIgnoreCase("Yes")) score += 30;
      if (distance > 200) score += 20;

      String tier;
      if (score >= 80) tier = "Tier-1 Urgent";
      else if (score >= 40) tier = "Tier-2 Fast";
      else tier = "Tier-3 Standard";

      System.out.println("Priority Score: " + score + " | Tier: " + tier);

      input.close();
   }
}