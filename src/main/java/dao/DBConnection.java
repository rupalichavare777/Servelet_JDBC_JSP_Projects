package dao;

import java.sql.Connection;

import javax.sql.DataSource;

import com.mysql.cj.jdbc.MysqlDataSource;

public class DBConnection {
	private static DataSource dataSource;

    static {
        try {
            MysqlDataSource ds = new MysqlDataSource();
            ds.setServerName("localhost");
            ds.setPortNumber(3306);
            ds.setDatabaseName("fraud_detection_system");
            ds.setUser("root");
            ds.setPassword("root");

            dataSource = ds;

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        try {
            return dataSource.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
