
import org.testng.annotations.Test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import org.testng.Assert;

public class DatabaseTest {

    @Test
    public void verifyCustomerCount() throws Exception {

        String url = "jdbc:sqlite:/tmp/SDET-SQL/practice.db";

        try (Connection con = DriverManager.getConnection(url);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT COUNT(*) FROM customers")) {

            rs.next();

            int count = rs.getInt(1);

            Assert.assertEquals(count, 7);

            System.out.println("Customer count: " + count);
        }
    }
}
