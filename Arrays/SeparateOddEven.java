package Arrays;

public class SeparateOddEven {
    public static void main(String[] args) {
        int[] arr ={1,2,3,4,5,6,7,8,9};
        int [] even = new int[arr.length];
        int [] odd = new int[arr.length];
        int e=0;
        int o=0;
        for(int i=0; i<arr.length; i++){
            
            if(arr[i]%2==0){
                even[e]=arr[i];
                e++;
            }
            else{
                odd[o]=arr[i];
                o++;
            }
        }
        System.out.print("Even are ");
        for(int j=0; j<e; j++){ //j<e to print derired elements and j<even.length to print all elements
            System.out.print(even[j]+" ");
        }
        System.out.print(" Odd are ");
        for(int p=0; p<o; p++){
            System.out.print(odd[p]+" ");
        }
    }
}
