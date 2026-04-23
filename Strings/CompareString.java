public class CompareString {
    public void equalorno(String st, String str){
            if(st.equals(str)){
                System.out.println("Yes");
            }else{
                System.out.println("No");
            }
        }
    public static void main(String[] args) {
        String str= "foo";
        CompareString s = new CompareString();
        s.equalorno("foo",str);
    }

}
