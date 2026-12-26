module Ai.assisted.career.and.skill.recommendation.system {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;
    //requires org.xerial.sqlitejdbc; needed to make it lightweight


    opens Visuals to  javafx.fxml;
    exports Visuals;
}