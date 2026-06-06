package Domain;

import java.util.Random;

public class Users {
   private String id;
   private String username;
   private String password;
   private boolean state;

    public Users() {
        id=creatID();
        state=true;
    }

    public Users( String username, String password) {
        this.id = creatID();
        this.username = username;
        this.password = password;
        this.state = true;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean getState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    public String creatID(){
        StringBuilder sb=new StringBuilder("玩家");
        Random r=new Random();
        int num=r.nextInt(10);
        for(int i=0;i<5;i++){
            sb.append(num);
        }
        return sb.toString();
    }

}
