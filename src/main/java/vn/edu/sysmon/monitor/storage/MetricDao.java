package vn.edu.sysmon.monitor.storage;

import vn.edu.sysmon.protocol.Metric;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class MetricDao {

    private final Db db;

    public MetricDao(Db db) {
        this.db = db;
    }

    // Ghi nhieu Metric vao database theo lo
    public void insert(List<Metric> metrics) throws SQLException {

        if (metrics == null || metrics.isEmpty()) {
            return;
        }

        String sql = """
                INSERT INTO metrics (agent_id, cpu, ram, conn, ts)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = db.open()) {

            connection.setAutoCommit(false);

            try (PreparedStatement statement = connection.prepareStatement(sql)) {

                for (Metric metric : metrics) {
                    statement.setString(1, metric.getAgentId());
                    statement.setDouble(2, metric.getCpu());
                    statement.setDouble(3, metric.getRam());
                    statement.setInt(4, metric.getConn());
                    statement.setLong(5, metric.getTs());

                    statement.addBatch();
                }

                statement.executeBatch();
                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    // Tim danh sach Metric theo Agent
    public List<Metric> findByAgent(String agentId) throws SQLException {

        List<Metric> result = new ArrayList<>();

        String sql = """
                SELECT agent_id, cpu, ram, conn, ts
                FROM metrics
                WHERE agent_id = ?
                ORDER BY ts ASC
                """;

        try (Connection connection = db.open();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, agentId);

            try (ResultSet rs = statement.executeQuery()) {

                while (rs.next()) {

                    Metric metric = new Metric(
                            rs.getString("agent_id"),
                            rs.getDouble("cpu"),
                            rs.getDouble("ram"),
                            rs.getInt("conn"),
                            rs.getLong("ts")
                    );

                    result.add(metric);
                }
            }
        }

        return result;
    }
}