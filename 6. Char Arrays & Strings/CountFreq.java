public class CountFreq {
    public static void main(String[] args){
        String str = "Programming";
        char ch = 'g';
        int count = 0;

        for(int i = 0; i<str.length(); i++){
            if(str.charAt(i) == ch){
                count++;
            }
        }
        System.out.println(count);
    }
}
