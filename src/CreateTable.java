import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:student.db");
            Statement st = con.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT NOT NULL," +
                    "course TEXT," +
                    "age INTEGER" +
                    ");";

            st.execute(sql);
            System.out.println("Table created successfully!");
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
