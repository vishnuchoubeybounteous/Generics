package wildcard;
import java.util.*;

public class Extend {
    
    public static <T extends Number> void printItems(List<T> list){
       
        int sum=5;
        for(Number i:list){
            sum+=i.intValue();
        }
        System.out.println(sum);
    }

    public static void main(String args[]){
        List<Integer> list=Arrays.asList(3,5,6);
        List<? super Integer> l=new ArrayList<>();
        l.add(new Integer(5));
        l.add(new Double(6.5));

        printItems(list);
    }
}
