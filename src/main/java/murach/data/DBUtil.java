package murach.data;
import java.sql.*;

public class DBUtil {
    public static void closePreparedStatement(Statement ps) {
        if (ps != null) try { ps.close(); } catch (SQLException ignored) {}
    }
    public static void closeResultSet(ResultSet rs) {
        if (rs != null) try { rs.close(); } catch (SQLException ignored) {}
    }
}
