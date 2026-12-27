public class BankDepositBatchFilter {
     public static void main(String[] args) {

        int[] deposits = {99998, 0, 1300,0, 99999, 300};

        long total = 0;
        boolean flag=false;
        for(int i=0;i<deposits.length;i++){
            if(deposits[i]==0){
                flag=true; 
            }else if(deposits[i]==99999){
                System.out.println("Emergency freeze triggered!");
                break;
            }else total+=deposits[i];
        }
        if(flag){
            System.out.println("Skipped canceled slip");
        }
        System.out.println(total);

 }
}
