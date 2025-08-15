
package database;

import java.sql.*;//imports everything at onece

//Class to establish connection

public class DBConnection {
  //Every code that we write has to be inside this constructor
    Connection conn;//will be used to store the connection part of the code
    public DBConnection(){
        //Step one; Load Driver
       try{
        Class.forName("org.postgresql.Driver");// we only need this line, the rest of the parts 
        System.out.println("Driver Loaded Successfully");
       }
        catch(ClassNotFoundException cnfe){
            System.out.println(cnfe.getMessage());
        }
    
        //step2; Establish Connection
        //Declare them as local variables 
        //Exception handling; try and catch to run the program
        try{
        //api:dbms://server:portNumber//databaseName    
        String url="jdbc:postgresql://10.51.49.148:5432/university";
        String user="postgres";
        String password="Jeruto@17";
        //store our connection in the variable of type connection
        
        conn=DriverManager.getConnection(url, user, password);//solve the error by creating these variables
        }catch(SQLException sqle){
        System.out.println(sqle.getMessage());}
    }
}
