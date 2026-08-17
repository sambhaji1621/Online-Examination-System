package exam_sys;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExamService {
	static Scanner sc = new Scanner(System.in);
	
	public void startExam(int userId) {
		int score = 0;
		int total = 0;
		
		try (Connection con = DBConnection.getConnection()) {
			String query = "SELECT * FROM questions";
			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();
			
			System.out.println("\n--- Exam Started ---");
			while(rs.next()) {
				total++;
				System.out.println("\nQ" + total + ": " + rs.getString("q_text"));
				System.out.println("1. " + rs.getString("opt1"));
				System.out.println("2. " + rs.getString("opt2"));
				System.out.println("3. " + rs.getString("opt3"));
				System.out.println("4. " + rs.getString("opt4"));
				
				int ans = -1;
				while(true) {
					System.out.println("Enter your answer (1-4):");
					try {
						ans = sc.nextInt();
						sc.nextLine();
						break;
					} catch(InputMismatchException e) {
						System.out.println("Invalid input! Please enter a number.");
						sc.nextLine();
					}
				}
				
				if(ans == rs.getInt("correct_opt")) {
					score++;
				}
			}
			
			System.out.println("\nExam Finished!");
			System.out.println("Your Score: " + score + "/" + total);
			
			// Save result to DB
			String insertQuery = "INSERT INTO results (user_id, score, total_marks) VALUES (?, ?, ?)";
			PreparedStatement pst2 = con.prepareStatement(insertQuery);
			pst2.setInt(1, userId);
			pst2.setInt(2, score);
			pst2.setInt(3, total);
			pst2.executeUpdate();
			
		} catch (Exception e) {
			System.out.println("Error conducting exam.");
		}
	}
	
	public void viewAllResults() {
		try (Connection con = DBConnection.getConnection()) {
			String query = "SELECT r.id, u.username, r.score, r.total_marks FROM results r JOIN users u ON r.user_id = u.id";
			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();
			
			System.out.println("---------------------------------------------------------");
	    	System.out.println("| Result ID \t| Student Name \t| Score \t|");
	    	System.out.println("---------------------------------------------------------");
			while(rs.next()) {
				System.out.println("| " + rs.getInt("id") + " \t\t| " + rs.getString("username") + " \t\t| " + rs.getInt("score") + "/" + rs.getInt("total_marks") + " \t|");
				System.out.println("---------------------------------------------------------");
			}
		} catch (Exception e) {
			System.out.println("Error fetching results.");
		}
	}
}