package bank_app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Transection extends Main_bank {
   void tranc() throws SQLException {
	   Connection con=DriverManager.getConnection(url, user, pass);
	   System.out.println("enter your account number :");
	   Long acc_no=sc.nextLong();
	   String querry="select * from transactions where acc_no=(?)";
	   PreparedStatement ps = con.prepareStatement(querry);
	   ps.setDouble(1, acc_no);
	   ResultSet rs = ps.executeQuery();
	   System.out.println("Account number"+acc_no);
	   while(rs.next()) {
		   System.out.println("S_no        :"+rs.getInt(1));
		   System.out.println("Type        :"+rs.getString(3));
		   System.out.println("Amount      :"+rs.getDouble(4));
		   System.out.println("Date & Time :"+rs.getTimestamp(5));
		   System.out.println("---------------------------------------------");
	   }
	   
   }
}
