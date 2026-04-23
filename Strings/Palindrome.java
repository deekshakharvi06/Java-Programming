class Palindrome {
    public static void main(String[] args) {
        String str="radar";
        boolean isPalin=true;
        int i=0; int j=str.length()-1;
                while(i<j){
                    if(str.charAt(i)!=str.charAt(j)){
                        isPalin=false;
                        //System.out.println("out");
                        break;
                    }
                    i++;
                    j--;
                }
        if(isPalin){
            System.out.println("Palindrome");
        }else{
            System.out.println(" Not Palindrome");
        }
    }
}