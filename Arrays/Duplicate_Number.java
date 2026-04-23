package Arrays;

public class Duplicate_Number {
    public static void main(String[] args) {
        
        int[] arr= {3,4,2,3,4,6,7,8,9,7,6,4,1,0};
        boolean[] visited = new boolean[arr.length];
        System.out.print("Duplicates are ");
        for(int i=0; i<arr.length; i++){
            if(visited[i]) continue;
            boolean isdup=false;
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]==arr[j]){
                    visited[j]=true;
                    isdup=true;
                }
            }
            if(isdup){
                System.out.print(arr[i]+ " ");
            }
        }
    }

}
