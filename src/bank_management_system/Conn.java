package bank_management_system;

import java.sql.*;

public class Conn
{
    Connection c;
    Statement s;
    public Conn()
    {
        try
        {
            c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "YOUR_PASSWORD");
            s = c.createStatement();
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}
