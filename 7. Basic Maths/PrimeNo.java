public class PrimeNo {
 public static void main(String[] args) {
        int n = 9;
        boolean prime = true;

        for(int i = 2; i<=Math.sqrt(n); i++){
            if(n%i == 0){
                prime = false;
                break;
            }
        }
        //System.out.println(prime);
        if(prime){
            System.out.println("Prime: "+n);
        } else{
            System.out.println("Not Prime: "+ n);
        }
    }
    
}


/*
import java.util.*;
public class PrimeNo {

    ! n%2 == 0, not work why , read next line. it won't work if n = 9. it fail in this test case.
    ! A number is prime if it is divisible only by 1 and itself, so we need to check divisibility by all numbers from 2 up to √n.
    public static void main(String[] args) {
        int n = 9;
        boolean isPrime = true;

        if(n<=1){
            isPrime = false;
        } else{
            for(int i = 2; i<=Math.sqrt(n); i++){  //i<=n; also works but slower
                if(n%i == 0){
                    isPrime = false;
                    break;
                }
            }
        }

        if(isPrime){
            System.out.println("Prime: "+n);
        } else{
            System.out.println("Not Prime: "+ n);
        }
        
    }
}


*/