package practiceProjectForCollection;

import java.util.*;

public class UserManagementModule {
    static void main() {




        List<User> userList = new ArrayList<>();
         userList.add(new User("Akshay", new HashSet<>(Arrays.asList("USER","ADMIN")),true));
         userList.add(new User("Vignesh",new HashSet<>(Arrays.asList("MANAGER")),true));
         userList.add(new User("Soham", new HashSet<>(Arrays.asList("USER")),true));


         // Get all Users
       /* for(User user : userList){

            System.out.println("User Name :" + user.getName() + " , Role :"+ user.getRole()+" , IsActive :"+user.getIsActive());
        }*/

        // Remove Users whoes Status is In Active

        Iterator<User> it = userList.iterator();

        while(it.hasNext()){
            if(!it.next().getIsActive()){
                it.remove();
            }
        }

        for(User user : userList){

            System.out.println("User Name :" + user.getName() + " , Role :"+ user.getRole()+" , IsActive :"+user.getIsActive());
        }


        Map<String,Integer> map = new HashMap<>();

        for(User user : userList){
           for(String role : user.getRole()){
               map.put(role,map.getOrDefault(role,0)+1);
           }
        }

        for(Map.Entry<String,Integer> role : map.entrySet()){
            System.out.println(role.getKey() +" : "+role.getValue() );
        }

    }
}
