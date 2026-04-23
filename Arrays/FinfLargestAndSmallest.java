package Arrays;

public class FinfLargestAndSmallest {
    public static void main(String[] args) {
        int[] arr={12,2,3,43,21,34,64,76,42,56};
        for(int i=0; i<arr.length;i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]<arr[j]){
                    int temp=arr[j];
                    arr[j]=arr[i];
                    arr[i]=temp;
                }
            }
        }
        System.out.println("Largest : "+arr[0]);
        System.out.println("Smallest : "+ arr[arr.length-1]);
    }
}
