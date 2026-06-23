

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCExample {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/JDBC_DEMO";

        String username = "root";


        String password = "Sree@2004";


        try {

            // Establish connection with MySQL
            Connection con = DriverManager.getConnection(

                    url,

                    username,

                    password

            );


            System.out.println("Connected Successfully");


            // Create Statement object
            Statement st = con.createStatement();


            // Execute SQL query
            ResultSet rs = st.executeQuery(

                    "SELECT * FROM users"

            );


            // Read rows one by one
            while (rs.next()) {

                int id = rs.getInt("id");

                String name = rs.getString("name");

                int age = rs.getInt("age");


                System.out.println(

                        id + " "

                        + name + " "

                        + age

                );

            }


            // Close connection
            con.close();

        }

        catch (Exception e) {

            System.out.println(e);

        }

    }

}