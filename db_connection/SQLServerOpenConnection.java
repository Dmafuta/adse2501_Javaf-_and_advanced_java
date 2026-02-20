package edu.adse2501.db_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Java class that will be used to create a connection to a Microsoft
 * SQL Server Database
 * @author Administrator
 */
public class SQLServerOpenConnection {
    
    // Class Constants that will be used to connect to the database
    private static final String DBURL = "jdbc:sqlserver://DESKTOP-VKRMBR2;"
           + "\\databaseName=Dennis_adse2501_CollegeDB;trustServerCertificate=true;encrypt=true"; 
    private static final String USERNAME="Java_Sem2";
    private static final String PASSWORD="Jav@_S3m2!";
    private static final Logger LOGGER=Logger.getLogger(SQLServerOpenConnection.class.getName());
    
    public Connection createConnection()
    {
        Connection conn = null;
        try
        {
            conn = DriverManager.getConnection(DBURL, USERNAME, PASSWORD );
        }catch(SQLException sqle)
        {
//            System.err.println("SQL State: " + sqle.getSQLState() + " | Error Code: " + sqle.getErrorCode());
            System.err.println("""
                               Sorry the connection to the database failed
                               Please verify that the connection parameters are correct and that the server is running and try again!""");
        }
        return conn;
    }
    
    public static void closeConnection(Connection conn)
    {
        if(conn != null)
        {
            try
            {
                conn.close();
                LOGGER.info("Database connection closed successfully");
            }catch(SQLException sqle)
            {
                LOGGER.log(Level.SEVERE,"Failed to close databse connection", sqle.getLocalizedMessage());
            }   
        }
    }
    
    public static void main(String[] args) {
        
        SQLServerOpenConnection db = new SQLServerOpenConnection();
        try {
            Connection conn = db.createConnection();
            if (conn != null) 
            {
                System.out.println("SUCCESS: Connected!");
                closeConnection(conn);
            } else 
            {
                System.out.println("FAILED: Returned null.");
            }
            } catch (Exception e) 
            {
                e.printStackTrace();
            }
    }
}
