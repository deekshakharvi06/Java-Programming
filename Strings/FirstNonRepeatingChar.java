public class FirstNonRepeatingChar {
     public static void main(String[] args) {
        String str= "hhelloyk";
        
        for(int i=0; i<str.length(); i++){
            int count=0;
            for(int j=0; j<str.length(); j++){
                if(str.charAt(j)==str.charAt(i)){
                    count++;
                }
            }
                if(count==1){
                System.out.println("First non repeating char : "+ str.charAt(i));
                break;
                }
            
        }
        
    }

}
