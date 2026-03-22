import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MySqlConnection {
    public static void main(String[] args) {
        // 1. Database details
        String url = "jdbc:mysql://localhost:3306/sakila"; // Sakila database ka sahi path
        String user = "root";
        String password = "Mukhtar@123";

        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // 2. Driver load karna
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 3. Connection establish karna (Ab yeh 'url' variable use karega)
            System.out.println("Connecting to database...");
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection Successful!");

            // 4. Query execute karna
            stmt = con.createStatement();
            String sql = "SELECT * FROM city " +
                    "where city_id=6 or city_id=7";
            rs = stmt.executeQuery(sql);

            // 5. Data ko print karna
            while (rs.next()) {
                // Sakila ki 'city' table mein pehla column ID aur doosra City Name hota hai
                System.out.println("ID: " + rs.getInt(1) + ", City: " + rs.getString(2));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 6. Resources band karna
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
                System.out.println("Connection Closed.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
