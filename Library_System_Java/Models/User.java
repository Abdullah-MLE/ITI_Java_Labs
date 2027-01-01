package Models;
public class User{
   private String username;
   private String password;
   private String name;
   private String phone;
   private String role;
   private boolean is_active;
public User(String username,
         String password,
         String name,
         String phone,
         String role,
         boolean is_active) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.phone = phone;
        this.role = role;
        this.is_active = is_active;
    }
    public String getUserName(){
        return username;
    }

    public String getUsername(){
        return username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getPhone(){
        return phone;
    }

    public void setPhone(String phone){
        this.phone = phone;
    }

    public String getRole(){
        return role;
    }

    public void setRole(String role){
        this.role = role;
    }

    public boolean getIs_active(){
        return is_active;
    }

    public void setIs_active(boolean is_active){
        this.is_active = is_active;
    }

    public boolean isActive(){
        return is_active;
    }

    public void setIsActive(boolean is_active){
        this.is_active = is_active;
    }

}