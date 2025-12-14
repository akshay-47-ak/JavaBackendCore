package practiceProjectForCollection;

import java.util.Set;

public class User {

    private String name;
    private  Set<String>  role;
    private boolean  isActive;

    public User(String name, Set<String> role, boolean isActive){
        this.name = name;
        this.role = role;
        this.isActive = isActive;
    }

    public String getName() {
        return name;
    }
    public Set<String> getRole(){
        return role;
    }

    public boolean getIsActive(){
        return isActive;
    }
}
