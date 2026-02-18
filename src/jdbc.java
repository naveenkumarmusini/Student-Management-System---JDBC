import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class jdbc {
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/crud";
	private static final String username="root";
	private static final String password="9603139495@Rocky";
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int ch;
		do {
		partydetails();
		
		ch=Integer.parseInt(sc.next());
		switch (ch) {
		case 1:
			addstudent();
			break;
		case 2:
			deletestudent();
			break;
		case 3:
			updatestudent();
			break;
		case 4:
			getall();
			break;
		case 5:
			getby();
			break;
		case 6:
			System.exit(0);
		default:
			System.out.println("Invalid Option.");
		}
		}
		while(ch>0);
}
	private static void getby() {
		try {
			Class.forName(null);
			Connection conn=DriverManager.getConnection(null, null, null);
			PreparedStatement pmst=conn.prepareStatement(null);
			pmst.executeUpdate();
			pmst.close();
			conn.close();
			} catch (Exception e) {
			e.printStackTrace();
		}		
	}
	private static void getall() {
		try {
			Class.forName(null);
			Connection conn=DriverManager.getConnection(null, null, null);
			PreparedStatement pmst=conn.prepareStatement(null);
			pmst.executeUpdate();
			pmst.close();
			conn.close();
			} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private static void updatestudent() {
		try {
			Class.forName(null);
			Connection conn=DriverManager.getConnection(null, null, null);
			PreparedStatement pmst=conn.prepareStatement(null);
			pmst.executeUpdate();
			pmst.close();
			conn.close();
			} catch (Exception e) {
			e.printStackTrace();
		}	
	}
	private static void deletestudent() {
		try {
			Scanner sc=new Scanner(System.in);
			Class.forName(driver);
			Connection conn=DriverManager.getConnection(url, username, password);
			String sql="delete from registration where name=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			System.out.println("Enter Name: ");
			pmst.setString(1, sc.nextLine());
			int i=pmst.executeUpdate();
			if(i==1) {
				System.out.println("Successfully deleted");
			}
			else {
				System.out.println("Not deleted");
			}
			pmst.close();
			conn.close();
			} catch (Exception e) {
			e.printStackTrace();
		}	
	}
	private static void addstudent() {
		
		try {
			Scanner sc=new Scanner(System.in);
			Class.forName(driver);
			Connection conn=DriverManager.getConnection(url, username, password);
			String sql="insert into registration(name,pinnumber,email,password)values(?,?,?,?)";
			PreparedStatement pmst=conn.prepareStatement(sql);
			System.out.println("Enter Name: ");
			pmst.setString(1, sc.nextLine());
			System.out.println("Enter Pin number: ");
			pmst.setString(2, sc.nextLine());
			System.out.println("Enter Email: ");
			pmst.setString(3, sc.nextLine());
			System.out.println("Enter Password: ");
			pmst.setString(4, sc.nextLine());
			int i=pmst.executeUpdate();
			if(i>0) {
				System.out.println("Successfully Inserted");
			}
			else {
				System.out.println("Not Inserted");
			}
			pmst.close();
			conn.close();
			} catch (Exception e) {
			e.printStackTrace();
		}	
	}
	private static void partydetails() {
		System.out.println("Enter the party which you want to vote: ");
		System.out.println("\t1.Add Student");
		System.out.println("\t2.Delete Student");
		System.out.println("\t3.Update Student Details");
		System.out.println("\t4.Fetch all Students Data");
		System.out.println("\t5.Fetch Single Student Data");
		System.out.println("\t6.Exit");
	}
}
