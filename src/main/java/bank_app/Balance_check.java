package bank_app;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class Balance_check extends Main_bank {
	void balance() throws SQLException {
		System.out.println("Enter account number :");
		Long acc_no=sc.nextLong();
 Connection con=DriverManager.getConnection(url,user,pass);
 
 
 String querry3 = "select count(*) from accounts where acc_no=(?)";
	PreparedStatement ps3 = con.prepareStatement(querry3);
	ps3.setLong(1, acc_no);
	ResultSet rs = ps3.executeQuery();
	int row = 0;
	if (rs.next()) {
		row = rs.getInt(1);
	}
	if (row != 0) {

		CallableStatement cs = con.prepareCall("call show_bal(?,?);");
		cs.setLong(1, acc_no);
		cs.registerOutParameter(2, Types.DOUBLE);
		cs.execute();
		System.out.println("Your account balance is :" + cs.getDouble(2)+" Rs");

	}else {
		System.err.println("Enter valid account number !!");
	}
	System.out.println();
	
}
}
