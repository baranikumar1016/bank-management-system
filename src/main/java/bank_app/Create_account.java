package bank_app;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

class Create_account extends Main_bank {
	void create() throws SQLException {

		System.out.println("Enter your account number :");
		Long acc_no = sc.nextLong();

		sc.nextLine();

		System.out.println("Enter your name :");
		String cus_name = sc.nextLine();

		System.out.println("Enter deposit amount");
		Double amount = sc.nextDouble();

		Connection con = DriverManager.getConnection(url, user, pass);
		CallableStatement st = con.prepareCall("{call crtacc(?,?,?)}");
		st.setLong(1, acc_no);
		st.setString(2, cus_name);
		st.setDouble(3, amount);
		st.executeUpdate();
		System.out.println("Your account was created sucessfully !!");
		System.out.println();

	}

}
