import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.*;
import java.util.Iterator;

public class arraylistex {

    public static void main(String args[]){
        ArrayList<Integer> values=new ArrayList<Integer>(Arrays.asList(10,20,30));
        ArrayList<String> str= new ArrayList<String>(Arrays.asList("A","B","C","D"));
        values.add(40);

//        System.out.println(values.get(1));
//        for(int i=0;i<values.size();i++){
//            System.out.print(values.get(i)+" ");
//        }
//        for(int x:values){
//            System.out.println(x);
//        }
//        Iterator<Integer>it=values.iterator();
//        while(it.hasNext()){
//            System.out.print(it.next()+" ");
//        }
//        values.remove("10");
//        System.out.print(values);
       // str.remove("D");

        System.out.print(str);
    }
}
