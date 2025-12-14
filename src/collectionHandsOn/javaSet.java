package collectionHandsOn;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class javaSet {

    public static void main(String[] args) {

        Set s = new HashSet();

        s.add("Satara");
        s.add("kolhapur");
        s.add("Sangli");
        s.add("Satara");

        for(Object a : s){
            System.out.println(a);
        }


    }

}

