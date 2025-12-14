package collectionHandsOn;

import java.util.HashMap;
import java.util.Map;

public class javaMap {

    public static void main(String[] args) {

        Map<Integer,String> map = new HashMap<>();

        map.put(1,"Akshay");
        map.put(2,"Adarsh");

        for(Map.Entry<Integer,String> entry : map.entrySet()){
            System.out.println(entry.getKey()+"   "+ entry.getValue());
        }


    }

}
