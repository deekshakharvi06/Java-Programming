package Arrays;

public class SecondSmallest {
    public static void main(String[] args) {
        int[] arr={4,2,6,7,5,45,3,56,893,58};
        //with sorting
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]>arr[j]){
                    int temp=arr[j];
                    arr[j]=arr[i];
                    arr[i]=temp;
                }
            }
        }
        System.out.println("Second smallest: "+arr[1]);
        System.out.println("Second largest: "+arr[arr.length-2]);

        //without sorting
        int smallest=arr[0];
        int secondSmallest=arr[1];
        for(int i=0; i<arr.length; i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }else if(arr[i]>smallest && arr[i]<secondSmallest){
                smallest=secondSmallest;
                secondSmallest=arr[i];
            }
        }
        System.out.println("Second smallest : "+ secondSmallest);
    }
}
