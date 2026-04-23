package Arrays;

public class Second_Largest {
    public static void main(String[] args) {
        int[] arr= {1,2,3,2,14,5,8,7,4,9,23,12,178,54,67,34, 99, 105, 100};
        int largest=0;
        int second_largest=0;
        for(int i=0; i<arr.length;i++){
            if(arr[i]>largest){
                second_largest=largest;
                largest=arr[i];
            }else if(arr[i]<largest && arr[i]>second_largest){
                second_largest=arr[i];
            }
        }
        System.out.println("Second largest is : " + second_largest +", largest :"+largest);
    }
}
