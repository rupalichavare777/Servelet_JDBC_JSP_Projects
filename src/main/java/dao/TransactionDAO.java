package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.Transaction;

public class TransactionDAO {
	public static void save(Transaction t) {
		String sql="Insert into transactions values(?,?,?,?,?)";
		
		try {
			Connection conn=DBConnection.getConnection();
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setInt(1, t.txId);
			ps.setDouble(2, t.amount);
			ps.setString(3, t.location);
			ps.setString(4, t.merchant);
			ps.setString(5, t.time);
			
			ps.executeUpdate();
			
		}catch (Exception e) {
			// TODO: handle exception
		}
	}

}
