import java.util.Scanner;

class WaterBill {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      double usage = input.nextDouble();

      double firstSlabLimit = 20;
      double secondSlabLimit = 30;
      double firstSlabRate = 15;
      double secondSlabRate = 28;
      double thirdSlabRate = 42;

      double usageCharge = 0;

      if (usage <= 20) {
         usageCharge = usage * firstSlabRate;
      } else if (usage <= 50) {
         usageCharge = (firstSlabLimit * firstSlabRate) + ((usage - 20) * secondSlabRate);
      } else {
         usageCharge = (firstSlabLimit * firstSlabRate) + (secondSlabLimit * secondSlabRate) + ((usage - 50) * thirdSlabRate);
      }

      double rebateLimit = 15;
      double rebateAmount = 100;
      double levyLimit = 60;
      double levyPercent = 12;

      double rebate = 0;
      double levy = 0;

      if (usage < rebateLimit) {
         rebate = rebateAmount;
      } else if (usage > levyLimit) {
         levy = usageCharge * levyPercent / 100;
      }

      double totalBill = usageCharge - rebate + levy;

      if (usage > levyLimit) {
         System.out.printf("Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f", usageCharge, levy, totalBill);
      } else if (usage < rebateLimit) {
         System.out.printf("Usage Charge: Rs %.2f | Rebate: Rs %.2f | Total: Rs %.2f", usageCharge, rebate, totalBill);
      } else {
         System.out.printf("Usage Charge: Rs %.2f | Total: Rs %.2f", usageCharge, totalBill);
      }

      input.close();
   }
}