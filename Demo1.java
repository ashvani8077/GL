import java.sql.*;

public class Demo1{
    public static void main(String []args){
        String driver="org.postgresql.Driver";
        String url="";
        ResultSet rsObj=null;
        Connection con=null;
        Statement stmt=null;
        String username="system";
        String password="oracle";
        try{
            Class.forName(driver);
            con=DriverManager.getConnection(url, username, password);
            stmt=con.createStatement();
            String query="Select * from student";
            rsObj=stmt.executeQuery(query);
            int count=00;
            while(rsObj.next()){
                count++;
            }
            System.out.println(count+" no of row in the database");
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}