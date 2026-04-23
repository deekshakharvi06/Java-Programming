package Numbers;

import java.util.ArrayList;
import java.util.List;

public class SortAndListNum {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(50);
        list.add(70);
        list.add(30);
        list.add(20);
        list.add(80);
        list.add(40);
        System.out.println(list);
        int temp;
        for(int i=0; i<list.size(); i++){
            for(int j=i+1; j<list.size(); j++){
                if(list.get(j)>list.get(i)){
                    temp=list.get(j);
                    list.set(j,list.get(i));
                    list.set(i,temp);
                }
            }
        }
        System.out.println(list);
        for(int i=0; i<3; i++){
            System.out.print(list.get(i)+" ");
        }
        
    }

}
