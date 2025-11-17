package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class FraudLogDAO {
	public static void save(int txId,String fraudType) {
		String sql="insert into fraud_logs(txId,fraud_type) values(?,?)";
		
		try {
			Connection conn=DBConnection.getConnection();
			PreparedStatement ps=conn.prepareStatement(sql);
			
			ps.setInt(1, txId);
			ps.setString(2, fraudType);
			
			ps.executeUpdate();
			
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

}
