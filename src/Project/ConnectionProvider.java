

package Project;
import java.sql.Connection;
import java.sql.DriverManager;


public class ConnectionProvider {
    public static Connection getCon()
    {
        try 
        { 
           Class.forName("com.mysql.cj.jdbc.Driver");
           Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel","root","1771");
        return con;
        
        }
            catch(Exception e)
            {
                System.out.println(e);
      return null;
            }
    }
}
