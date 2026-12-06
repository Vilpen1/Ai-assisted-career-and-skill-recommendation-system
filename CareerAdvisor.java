public class CareerAdvisor {
    private int id;
    private String fullName;
    private String userName;
    private String password;
    private String email;



    public CareerAdvisor(int id, String fullName, String userName, String password, String email) {
        this.id = id;
        this.fullName = fullName;
        this.userName = userName;
        this.password = password;
        this.email = email;

    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public void CreateCareerProfile(){

    }
    public void UpdateCareerProfile(){
    }
    public void DeleteCareerProfile(){
    }

    public void ViewStudentRecommendation(){
    }

    //Dev resource = development resource, will be used by students if they want to further their skills.
    public void CreateDevResource(){

    }
    public void UpdateDevResource(){}
    public void DeleteDevResource(){}



}
