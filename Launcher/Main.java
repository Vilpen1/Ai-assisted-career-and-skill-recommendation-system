package Launcher;

import database.Database;
import visuals.AppInterFace;

import javafx.application.Application;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to Kafca, your Ai assisted application designed to help students find their careers.");

        Database db = new Database("kafka","kafka123");
        db.Connect();
        Application.launch(AppInterFace.class, args);
        try {
            db.Disconnect();
        } catch (NullPointerException e) {
            System.err.println("There was Nothing to Disconnect"+e.getMessage());
        }

    }


        private void browse(){
        }

        private void CareerTest(){
        }
        private void home(){}
}

