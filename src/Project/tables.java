/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;

import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author DELL
 */
public class tables {

    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        try {
            con = ConnectionProvider.getCon();
            st = con.createStatement();
            st.executeUpdate("CREATE TABLE users (userName VARCHAR(200),email VARCHAR(50), password VARCHAR(50),address VARCHAR(100))");
            st.executeUpdate("CREATE TABLE room (roomNo VARCHAR(10),roomType VARCHAR(200),bed VARCHAR(200),price int,status VARCHAR(20))");
            st.executeUpdate("CREATE TABLE customer (id int,name VARCHAR(200),mobileNumber VARCHAR(20),nationality VARCHAR(200),gender VARCHAR(50),email VARCHAR(400),idProof VARCHAR(300),address VARCHAR(600),checkIn VARCHAR(50),roomNo VARCHAR(20),bed VARCHAR(200),roomType VARCHAR(200),pricePerDay int,numberOfDaysStay int,totalAmount VARCHAR(200),checkOut VARCHAR(50))");
            JOptionPane.showMessageDialog(null, "Table Created Successfully");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try {
                con.close();
                st.close();
            } catch (Exception e) {

            }
        }

    }

}
