package exam_sys;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainSevice {
	
	public static Scanner sc = new Scanner(System.in);
	private static UserService users = new UserService();
	private static QuestionService questions = new QuestionService();
	private static ExamService exam = new ExamService();
	
	public static void main(String[] args) {
		System.out.println("Connecting to Database...");
		if(DBConnection.getConnection() == null) {
			System.out.println("Shutting down due to DB error.");
			return;
		}
		
		while(true) {
			System.out.println("\n-----------Login to Online Examination System-----------");
			System.out.println("Enter Username :");
			String uname = sc.next();
			System.out.println("Enter Password :");
			String pass = sc.next();
			
			User loggedInUser = users.login(uname, pass);
			
			if(loggedInUser != null) {
				System.out.println("\nWelcome, " + loggedInUser.getUsername() + "!");
				if(loggedInUser.getRole().equalsIgnoreCase("admin")) {
					adminMenu();
				} else {
					studentMenu(loggedInUser.getUserId());
				}
			} else {
				System.out.println("Invalid Credentials! Try again.");
			}
		}
	}
	
	public static void adminMenu() {
		boolean flag = true;
		while(flag) {
			System.out.println("\n------------ Admin Menu ------------");
			System.out.println("1. Add Question");
			System.out.println("2. View All Questions");
			System.out.println("3. Delete Question");
			System.out.println("4. Add Student");
			System.out.println("5. View All Students");
			System.out.println("6. View All Exam Results");
			System.out.println("7. Logout");
			
			int ch = -1;
			try {
				ch = sc.nextInt();
				sc.nextLine();
			} catch (InputMismatchException e) {
				System.out.println("Invalid input! Please enter a number.");
				sc.nextLine(); 
				continue;
			}
			
			switch(ch) {
				case 1 -> questions.addQuestion();
				case 2 -> questions.viewQuestions();
				case 3 -> {
					System.out.println("Enter Question ID to delete:");
					int id = -1;
					try {
						id = sc.nextInt();
						sc.nextLine();
					} catch (InputMismatchException e) {
						System.out.println("Invalid input! Please enter a valid number.");
						sc.nextLine(); 
						continue;
					}
					questions.deleteQuestion(id);
				}
				case 4 -> users.addStudent();
				case 5 -> users.viewAllStudents();
				case 6 -> exam.viewAllResults();
				case 7 -> {
					System.out.println("Logging out...");
					flag = false;
				}
				default -> System.out.println("Invalid choice.");
			}
		}
	}
	
	public static void studentMenu(int userId) {
		boolean flag = true;
		while(flag) {
			System.out.println("\n------------ Student Menu ------------");
			System.out.println("1. Start Exam");
			System.out.println("2. Logout");
			
			int ch = -1;
			try {
				ch = sc.nextInt();
				sc.nextLine();
			} catch (InputMismatchException e) {
				System.out.println("Invalid input! Please enter a number.");
				sc.nextLine(); 
				continue;
			}
			
			switch(ch) {
				case 1 -> exam.startExam(userId);
				case 2 -> {
					System.out.println("Logging out...");
					flag = false;
				}
				default -> System.out.println("Invalid choice.");
			}
		}
	}
}
