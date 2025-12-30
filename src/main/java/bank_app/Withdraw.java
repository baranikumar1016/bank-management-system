package bank_app;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jdk.internal.org.objectweb.asm.Type;

public class Withdraw extends Main_bank {
	void withdraw_amt() throws SQLException {
		System.out.println("Enter account number :");
		Long acc_num = sc.nextLong();
		System.out.println("Enter withdrwal amount");
		Double amt = sc.nextDouble();
		Connection con = DriverManager.getConnection(url, user, pass);
		CallableStatement cl = con.prepareCall("call show_bal(?,?);");
		cl.setLong(1, acc_num);
		cl.registerOutParameter(2, Type.DOUBLE);
		cl.execute();
		double bal = cl.getDouble(2);
		String querry3 = "select count(*) from accounts where acc_no=(?)";
		PreparedStatement ps3 = con.prepareStatement(querry3);
		ps3.setLong(1, acc_num);
		ResultSet rs = ps3.executeQuery();
		int row = 0;
		if (rs.next()) {
			row = rs.getInt(1);
		}
		if (row > 0) {

		} else {
			System.err.println("pls enter valid account number !!");
		}
		if (bal >= amt) {
			String querry1 = "update accounts set balance = balance-(?) where acc_no =(?);";
			PreparedStatement ps = con.prepareStatement(querry1);
			ps.setDouble(1, amt);
			ps.setLong(2, acc_num);
			ps.executeUpdate();
			System.out.println("pls collect your amount !!");
//for update the transaction 
			String querry2 = "insert into transactions (acc_no,type,amount) values (?,?,?);";
			PreparedStatement ps2 = con.prepareStatement(querry2);
			ps2.setLong(1, acc_num);
			ps2.setString(2, "Debited");
			ps2.setDouble(3, amt);
			ps2.executeUpdate();
		} else {
			System.out.println("insufficient balance !!");
		}
// for update the transactions

		System.out.println();

	}

}
