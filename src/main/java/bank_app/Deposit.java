package bank_app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Deposit extends Main_bank {
	void Deposit() throws SQLException  {
		System.out.println("Enter account number :");
		long acc_no = sc.nextLong();
		System.out.println("Enter deposit amount :");
		Double amt = sc.nextDouble();
		String querry = "update accounts set balance =balance + (?) where acc_no =(?) ; ";
		String querry2 = "insert into transactions (acc_no,type,amount) values (?,?,?);";
		Connection con = DriverManager.getConnection(url, user, pass);
		PreparedStatement ps = con.prepareStatement(querry);
		ps.setDouble(1, amt);
		ps.setLong(2, acc_no);
		ps.executeUpdate();

		PreparedStatement ps2 = con.prepareStatement(querry2);
		ps2.setLong(1, acc_no);
		ps2.setString(2, "Credited");
		ps2.setDouble(3, amt);
		ps2.execute();

		System.out.println("amount deposited !!");
		System.out.println();
	}

}
