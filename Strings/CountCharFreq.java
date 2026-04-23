public class CountCharFreq {
    public static void main(String[] args) {
        String str="hellloo";

        for(int i=0; i<str.length();i++){
            int count=0;
            boolean visited=false;
            for(int j=0; j<i; j++){
                if(str.charAt(i)==str.charAt(j)){
                    visited=true;
                    break;
                }
            }
            if(visited){
                continue;
            }
            for(int k=0; k<str.length(); k++){
                if(str.charAt(i)==str.charAt(k)){
                    count++;                }
            }
            System.out.println(str.charAt(i)+" : "+ count);
        }
        
    }
}
