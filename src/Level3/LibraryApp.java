package Level3;
import java.sql.*;
public class LibraryApp {

    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library", "root", "");

        Statement st = con.createStatement();
        st.execute("INSERT INTO books VALUES (1,'Java Basics','Available')");
        ResultSet rs = st.executeQuery("SELECT * FROM books");

        while (rs.next()) {
            System.out.println(rs.getInt(1) + " " + rs.getString(2));
        }
        con.close();
    }
}
