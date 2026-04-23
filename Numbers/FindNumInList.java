package Numbers;


import java.util.ArrayList;
import java.util.List;
class B{
    public boolean find(List<Integer> list, int num){
        for(int i=0; i<list.size(); i++){
          if(list.get(i)==num){
              return true;
          }
        }
        return false;
      }
}

public class FindNumInList {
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
        
        B b =new B();
        System.out.print("Found ? "+b.find(list, 20));
    }

}
