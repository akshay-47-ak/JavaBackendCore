package collectionHandsOn;

import java.util.*;

public class CollectionTraversing {

    public static void main(String[] args) {


        // Created a users Lists with String List
        List<String> users = new ArrayList<>();
        users.add("Akshay");
        users.add("Rahul");
        users.add("Munna");

        // Creating the map with Integer Key and String Value
        Map<Integer,String > map = new HashMap<>();
        map.put(1,"Programmer");
        map.put(2,"BackEnd Developer");
        map.put(3,"Frontend Developer");


        // Creating a hashset
        Set<String> set1 = new HashSet<>();
        set1.add("CEO");
        set1.add("Manager");
        set1.add("Scrum Master");

         // Traversing the Users List using the For Each
        for(String user : users){
            System.out.println("Users :" + user);
        }

        /*We can't Iterate the HashMap using the for loop becuase it does not content the
                index*/
     /*   for(int i=0; i<map.size(); i++){
            System.out.println("Job Role :"+ );
        }*/
        System.out.println("Printing Hash set Using ITERATOR");
        Iterator<String> it  = set1.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        for(int i = 0; i<users.size(); i++){

            System.out.println("User :"+users.get(i));
        }

    }

}
