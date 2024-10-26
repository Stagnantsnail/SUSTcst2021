package util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class ScenarioDAO {
    public static ResultSet getScenarioByGroup(String scenarioGroup) throws SQLException {
        Connection conn = JDBCutils.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM TB_SCENARIO WHERE SCENARIO_GROUP = ?");
        ps.setString(1, scenarioGroup);
        return ps.executeQuery();
    }

    public static boolean deleteScenario(String scenarioGroup) throws SQLException {
        Connection conn = JDBCutils.getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM TB_SCENARIO WHERE SCENARIO_GROUP = ?");
        ps.setString(1, scenarioGroup);
        int result = ps.executeUpdate();
        JDBCutils.close(conn);
        return result > 0;
    }

    public static boolean updateScenario(String scenarioGroup, String scenarioNo, String scenarioIllustrate) throws SQLException {
        Connection conn = JDBCutils.getConnection();
        PreparedStatement ps = conn.prepareStatement("UPDATE TB_SCENARIO SET SCENARIO_NO = ?, SCENARIO_ILLUSTRATE = ?, UPDATE_DATE = ? WHERE SCENARIO_GROUP = ?");
        ps.setString(1, scenarioNo);
        ps.setString(2, scenarioIllustrate);
        ps.setDate(3, new Date(System.currentTimeMillis()));
        ps.setString(4, scenarioGroup);
        int result = ps.executeUpdate();
        JDBCutils.close(conn);
        return result > 0;
    }
}