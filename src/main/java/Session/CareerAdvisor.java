package Session;

/*Description
* Advisor Identity and main principle of User Based/Role Based Access */

public class CareerAdvisor {
    private int AID;
    private String username;
    private String password;
    private String role;

    public int getAID() {
        return AID;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    private String getRole(){
        return role;
    }



    public CareerAdvisor(String username, String password){
        this.username = username;
        this.password = password;
    }

    public CareerAdvisor(int AID, String username, String password, String role) {
        this.AID = AID;
        this.username = username;
        this.password = password;
        this.role = role;
    }


}
