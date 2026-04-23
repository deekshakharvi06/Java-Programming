package Numbers;

import java.util.ArrayList;
import java.util.List;

public class SortAndListEven {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(101);
        list.add(50);
        list.add(73);
        list.add(37);
        list.add(20);
        list.add(89);
        list.add(40);
        System.out.println(list);
        int temp;
        for(int i=0; i<list.size(); i++){
            for(int j=i+1; j<list.size(); j++){
                if(list.get(j)<list.get(i)){
                    temp=list.get(j);
                    list.set(j,list.get(i));
                    list.set(i,temp);
                }
            }
        }
        System.out.println("Sorted list : "+list);
        System.out.println("Even Numbers are:");
        for(int i=0; i<list.size(); i++){
            if(list.get(i)%2==0){
                System.out.print(list.get(i)+" ");
            }
        }
        
    }

}
