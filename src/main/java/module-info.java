module Ai.assisted.career.and.skill.recommendation.system {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;
    requires org.xerial.sqlitejdbc;


    opens visuals to  javafx.fxml;
    exports visuals;
}