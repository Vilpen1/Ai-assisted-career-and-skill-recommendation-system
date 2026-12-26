package DataAccessObjects;

import Session.Student;

public interface StudentDAO {

/// This DAO (Data Access Object) is an interface for queries
/// Remember all declared methods must be overridden but the implementing class
/// Following that logic Career and Student can not share!
/* Use
 *
 * A DAO is simply a Declaration house for repeat methods (Polymorphism)
 *
 * Works well for uploading process and some hints to different methods for User/Student
 * In retrospect this is simply to have shown we understand how an Interface works
 * Also Useful as a coversheet as to what functions a new class that shares the interface needs to be considered useful
 */

    /* Browsing & Recommendation Controls */

    void saveRecommendation(int SID, int CID, int score, int matched, int missing);
    void addShortListCareer(int SID, int CID);
    void removeCareer(int SID, int CID);

    /* New User Controls*/
    boolean RegisterStudent(Student student);
}