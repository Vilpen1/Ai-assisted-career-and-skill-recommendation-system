package database;

import DataAccessObjects.UserDAO;
import Sessions.Career; //pass on a Career variable

public class CareerImplementation implements UserDAO {
    @Override
    public void updateQuery(String query) {}

    @Override
    public void createQuery(String query){}
    @Override
    public void deleteQuery(String query){}
    @Override
    public void selectQuery(String query){}
}
