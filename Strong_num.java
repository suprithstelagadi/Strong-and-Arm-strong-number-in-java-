package Strong_Amstrong_num;

public class Strong_num {
    public static void main(String[] args) {
        int num = 145;

        int save = num;

        int sum = 0;

  

        while (num != 0) {

            int r = num % 10;
            num = num / 10;
          

            int i ;  

             int ans = 1;   // imp
      

            for ( i = 1; i <= r; i++) {
                ans = ans * i;
            }
               sum = sum + ans;

        }

        if(sum == save){
            System.out.println("the number is strong ");
        }

        else{
            System.out.println("not atrong number");
        }

    }
}
