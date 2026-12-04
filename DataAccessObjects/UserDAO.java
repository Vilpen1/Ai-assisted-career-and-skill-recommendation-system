package DataAccessObjects;

public interface UserDAO {

/// This DAO (Data Access Object) is an interface for queries
/// Remember all declared methods must be overridden but the implementing class
/// Following that logic Career and Student can not share!
/* Use
 *
 * A DAO is simply a Declaration house for repeat methods (Polymorphism)
 *
 * Works well for uploading process and some hints to different methods for User/Student
 */

    /* CRUD Methods */

    void updateQuery(String query);

    void createQuery(String query);
    void deleteQuery(String query);

    void selectQuery(String query);
}
