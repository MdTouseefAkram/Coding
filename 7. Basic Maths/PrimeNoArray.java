public class PrimeNoArray {

     // Function to check if a number is prime
     public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i = 2; i<=Math.sqrt(n); i++){ //use <= not only < , it won;t work, gives wrong output
            if(n%i == 0){
                return false; //not prime
            }
        }
        return true; //prime hai
     }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,7,9,11};

        // plain loop to iterate over array
        for(int j = 0; j<arr.length; j++){
            int n = arr[j]; //first to store the array elements in int n

            if(isPrime(n)){
                System.out.println("Prime: "+n);
            } else{
                System.out.println("Not Prime: "+n);
            }
        }

        
    }
}

