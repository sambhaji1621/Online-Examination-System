package exam_sys;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.InputMismatchException;
import java.util.Scanner;

public class QuestionService {
	static Scanner sc = new Scanner(System.in);
	
	public void addQuestion() {
		System.out.println("Enter Question Text:");
		String qText = sc.nextLine();
		System.out.println("Enter Option 1:");
		String opt1 = sc.nextLine();
		System.out.println("Enter Option 2:");
		String opt2 = sc.nextLine();
		System.out.println("Enter Option 3:");
		String opt3 = sc.nextLine();
		System.out.println("Enter Option 4:");
		String opt4 = sc.nextLine();
		
		int correct = -1;
		while(true) {
			System.out.println("Enter correct option number (1-4):");
			try {
				correct = sc.nextInt();
				sc.nextLine();
				if(correct >= 1 && correct <= 4) break;
				System.out.println("Must be between 1 and 4.");
			} catch(InputMismatchException e) {
				System.out.println("Invalid input! Please enter a number.");
				sc.nextLine();
			}
		}
		
		try (Connection con = DBConnection.getConnection()) {
			String query = "INSERT INTO questions (q_text, opt1, opt2, opt3, opt4, correct_opt) VALUES (?, ?, ?, ?, ?, ?)";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, qText);
			pst.setString(2, opt1);
			pst.setString(3, opt2);
			pst.setString(4, opt3);
			pst.setString(5, opt4);
			pst.setInt(6, correct);
			pst.executeUpdate();
			System.out.println("Question added successfully!");
		} catch (Exception e) {
			System.out.println("Error adding question.");
		}
	}
	
	public void viewQuestions() {
		try (Connection con = DBConnection.getConnection()) {
			String query = "SELECT * FROM questions";
			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();
			
			System.out.println("-------------------------------------------------------------------------");
	    	System.out.println("| Q ID \t| Question \t\t\t| Correct Opt \t|");
	    	System.out.println("-------------------------------------------------------------------------");
			while(rs.next()) {
				System.out.println("| " + rs.getInt("id") + " \t| " + rs.getString("q_text") + " \t\t| Option " + rs.getInt("correct_opt") + " \t|");
				System.out.println("-------------------------------------------------------------------------");
			}
		} catch (Exception e) {
			System.out.println("Error fetching questions.");
		}
	}
	
	public void deleteQuestion(int id) {
		try (Connection con = DBConnection.getConnection()) {
			String query = "DELETE FROM questions WHERE id=?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1, id);
			int rows = pst.executeUpdate();
			if(rows > 0) {
				System.out.println("Question deleted successfully!");
			} else {
				System.out.println("Question ID doesn't exist.");
			}
		} catch (Exception e) {
			System.out.println("Error deleting question.");
		}
	}
}