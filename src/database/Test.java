
package database;


public class Test {
    
  public static void main(String[] args){
          DBConnection db = new DBConnection();
          if(db.conn != null){
              System.out.println("✅ Connection is working!");
          }else{
           System.out.println("Connection Failed!");
          }
  }
}
