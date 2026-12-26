package DataAccessObjects;

import Session.Career;
import Session.CareerAdvisor;
import Session.Skill;
import Session.Student;

import java.util.List;

/// This interface implements Inheritance in an Abstract format
/// The classes that extends this interface must at minimum contain the following methods.
/* Definition
*
* This is an Interface.
*
* It is used by CareerImplementation to define Database Queries that utilise SQL to support the Logic Profile Systems
*
* In retrospect this could have been used more broadly across the Sessions Package to streamline the logic
* Especially with the Update SkillList, getRequirements and AddDegree methods
* Using a DAO structure would simplify the backend writing as well as the Database requirement and class structures
*/

public interface CareerDAO {

    /* Career Profile Controls */
    int createCareerProfile(Career career);
    Career loadCareerProfile(int CID); // This needs to be updated and utilised
    boolean updateCareerProfile(Career career);
    boolean deleteCareerProfile(int CID);
    List<Career> loadAllCareerProfiles();
    List<Skill> loadAllSkills();

    /* Advisor accounts */
    boolean RegisterAdvisor(CareerAdvisor Advisor);
    boolean DeleteAdvisor(int AID);
    CareerAdvisor findCareerAdvisor(String username, String password);
    List<Student> loadAllStudents(); //need to move this logic into CA controls


}
