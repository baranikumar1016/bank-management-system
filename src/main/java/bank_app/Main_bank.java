package bank_app;

import java.io.FileInputStream;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class Main_bank {
	static Properties pro = new Properties();
	static String url;
	static String user;
	static String pass;

	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) throws SQLException {

		try {
			String path = "Database_properties";
			pro.load(new FileInputStream(path));
			url = pro.getProperty("url");
			user = pro.getProperty("user");
			pass = pro.getProperty("password");
		} catch (Exception e) {
			System.err.println("Error loading database_properties");
		}
		int ch;
		do {
			System.out.println("wellcome to Spartenz Bank");
			System.out.println("/////////////////////////");
			System.out.println();
			System.out.println("1. CREATE ACCOUNT");
			System.out.println("2. DEPOSIT AMOUNT ");
			System.out.println("3. WITHDRAW AMOUNT");
			System.out.println("4. CHECK BALANCE");
			System.out.println("5. CHECK TRANSACTION HISTORY");
			System.out.println("Enter your choice :");
			ch = sc.nextInt();
			if (ch == 1) {
				Create_account ob1 = new Create_account();
				ob1.create();
			} else if (ch == 2) {
				Deposit ob2 = new Deposit();
				ob2.Deposit();

			} else if (ch == 3) {
				Withdraw ob3 = new Withdraw();
				ob3.withdraw_amt();
			} else if (ch == 4) {
				Balance_check ob4 = new Balance_check();
				ob4.balance();
			}else if (ch==5) {
				Transection ob5 = new Transection();
				ob5.tranc();
			}

			else if (ch == 0) {
				System.out.println("Thank you for using SpartenZ Bank. Goodbye! ");
				System.exit(0);
				System.out.println();
			} else {
				System.out.println("Choose the correct option !!");
				System.out.println();
			}
		} while (ch != 0);

	}

}
