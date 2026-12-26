package Session;

/*
* Student Stores student information during a session
*
*loadsSkills
* compareCareers for Student
* generateRecommendations
* loadRecommendHistory
*
* Methods of a user
* */

import java.sql.Date;
import java.time.LocalDate;


public class Student {
    private int SID;
    private String fullName;
    private String userName;
    private String password;
    private LocalDate dateOfBirth;
    private String address;
    private String gender;
    private String role = "Student"; // An idea I fixed at the Database level but never corrected



    public int getSID() {
        return SID;
    }
    public String getFullName() {
        return fullName;
    }
    public String getUserName() {
        return userName;
    }
    public String getPassword() {
        return password;
    }
    public String getRole(){return role;}
    public Date getDoB(){
        return dateOfBirth == null ? null : Date.valueOf(dateOfBirth);
    }
    public LocalDate getDateOfBirth(){
        return dateOfBirth;
    }
    public String getAddress(){
        return address;
    }
    public int getAge(){
        return dateOfBirth == null ? 0 : java.time.Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
    public String getGender(){
        return gender;
    }


    public void setSID(int SID) {
        this.SID = SID;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setDBDate(Date dateOfBirth){
        this.dateOfBirth = dateOfBirth == null ? null : dateOfBirth.toLocalDate();
    }
    public void setDatePick(LocalDate dob){
        this.dateOfBirth = dob;
    }
    public void setRole(String role){
        this.role = role;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public void setGender(String gender){
        this.gender = gender;
    }

    /* Constructors */

    public Student (){}
    public Student(String fullname, String gender, LocalDate dob, String address, String username, String password) {
        setFullName(fullname);
        setUserName(username);
        setPassword(password);
        setDatePick(dob);
        setAddress(address);
        setGender(gender);
        setRole("Student");
    }
    public Student (int SID, String fullName, String username,String password, Date dob, String address, String gender, String role) {
        setSID(SID);
        setFullName(fullName);
        setUserName( username);
        setPassword(password);
        setDBDate(dob);
        setAddress(address);
        setGender(gender);
        setRole(role);
    }
}
