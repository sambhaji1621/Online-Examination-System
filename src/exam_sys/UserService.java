package exam_sys;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class UserService {
	static Scanner sc = new Scanner(System.in);
	
	public User login(String user, String pass) {
		try (Connection con = DBConnection.getConnection()) {
			String query = "SELECT * FROM users WHERE username=? AND password=?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, user);
			pst.setString(2, pass);
			
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				return new User(rs.getInt("id"), rs.getString("username"), rs.getString("password"), rs.getString("role"));
			}
		} catch (Exception e) {
			System.out.println("Login error!");
		}
		return null;
	}
	
	public void addStudent() {
		System.out.println("Enter new student username:");
		String uname = sc.next();
		System.out.println("Enter new student password:");
		String pass = sc.next();
		
		try (Connection con = DBConnection.getConnection()) {
			String query = "INSERT INTO users (username, password, role) VALUES (?, ?, 'student')";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, uname);
			pst.setString(2, pass);
			pst.executeUpdate();
			System.out.println("Student added successfully!");
		} catch (Exception e) {
			System.out.println("Error adding student. Username might already exist.");
		}
	}
	
	public void viewAllStudents() {
		try (Connection con = DBConnection.getConnection()) {
			String query = "SELECT * FROM users WHERE role='student'";
			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();
			
			System.out.println("-------------------------------------------------");
	    	System.out.println("| User Id \t| Username \t\t|");
	    	System.out.println("-------------------------------------------------");
			while(rs.next()) {
				System.out.println("| " + rs.getInt("id") + " \t\t| " + rs.getString("username") + " \t\t|");
				System.out.println("-------------------------------------------------");
			}
		} catch (Exception e) {
			System.out.println("Error fetching students.");
		}
	}
}