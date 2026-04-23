package Arrays;

class A{
    public void rem(int[] arr){
        for(int i=0; i<arr.length ; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[j]==arr[i]){
                    arr[j]=0;
                }
            }
        }
        for(int i=0;i<arr.length; i++){
            if(arr[i]==0){
                continue;
            }
            System.out.print(arr[i]+ " ");
        }
    }
}

public class RemoveDuplicate {
    public static void main(String[] args) {
        A a = new A();
        int[] arr={1,2,3,3,3,4,5,6,6,6,7};
        a.rem(arr);
    }

}
