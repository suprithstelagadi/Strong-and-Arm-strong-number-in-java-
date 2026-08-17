package Strong_Amstrong_num;

public class Arm_Strong {
    public static void main(String[] args) {
        int num = 371;
        int count = 0;
        int save = num;


        int sum = 0;

        while(num !=0){
            int r = num % 10;
            num = num / 10;

            count ++;
        }

        num = save;  // important step bcz .. num is degenarated in previous step we need to restore it using this line  ..

        while(num!=0){

          int  r = num % 10;
          num = num / 10;
          int i;
            
          int ans = 1;   // important   ..
   

          for(i =1;i<= count;i++){
             ans = ans*r;
          }

          sum = sum +ans;
        }

        if(sum == save){
            System.out.println("the number is armStrong number");
        }
        else{
            System.out.println("the number is not arm strong");
        }
    }
}
