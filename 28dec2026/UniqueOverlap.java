 import java.util.ArrayList;

public class UniqueOverlap {
   public static void main(String[] args) {
      int[] shelfA = {10, 20, 20, 30, 50};
      int[] shelfB = {20, 30, 30, 40, 50};

      ArrayList<Integer> result = new ArrayList<>();
      int i = 0, j = 0;

      while (i < shelfA.length && j < shelfB.length) {
         if (shelfA[i] < shelfB[j]) {
            i++;
         } else if (shelfA[i] > shelfB[j]) {
            j++;
         } else {
            result.add(shelfA[i]);
            int value = shelfA[i];
            while (i < shelfA.length && shelfA[i] == value) i++;
            while (j < shelfB.length && shelfB[j] == value) j++;
         }
      }

      System.out.println("Unique Shared Codes: " + result);
   }
} 
