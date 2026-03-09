package Database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/Student_Management";
    private static final String USER = "postgres";
    private static final String PASSWORD = "mwiza@@456"; // <- put your real password here
    public static Connection getConnection(){

        try{
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }catch(Exception e){
            System.out.println("Connection Failed");
            e.printStackTrace();
        }

        return null;
    }
}