
package org.example;

import org.example.connection.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class SQLInjectionDemo {

    public static void main(String[] args) {

        String input = "' OR '1'='1";

        try (Connection con = DBConnection.getConnection()) {

            // Unsafe approach using Statement
            String unsafeSql =
                    "SELECT * FROM orders WHERE customer_name = '" + input + "'";

            Statement st = con.createStatement();
            ResultSet rs1 = st.executeQuery(unsafeSql);

            System.out.println("Unsafe Statement Result:");

            while (rs1.next()) {
                System.out.println(rs1.getString("customer_name"));
            }

            // Safe approach using PreparedStatement
            String safeSql =
                    "SELECT * FROM orders WHERE customer_name = ?";

            PreparedStatement ps = con.prepareStatement(safeSql);
            ps.setString(1, input);

            ResultSet rs2 = ps.executeQuery();

            System.out.println("\nSafe PreparedStatement Result:");

            if (!rs2.next()) {
                System.out.println("No matching records found.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
