package com.example.tx;

import java.util.List;
import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TxLogRepository {
    private final JdbcTemplate jdbcTemplate;

    public TxLogRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void clear() {
        jdbcTemplate.update("delete from tx_log");
    }

    public void log(String testCase, String step, String detail) {
        jdbcTemplate.update(
                "insert into tx_log(id, test_case, step, detail) values (?,?,?,?)",
                UUID.randomUUID().toString(),
                testCase,
                step,
                detail);
    }

    public long countFor(String testCase) {
        return jdbcTemplate.queryForObject(
                "select count(*) from tx_log where test_case = ?", Long.class, testCase);
    }

    public List<String> stepsFor(String testCase) {
        return jdbcTemplate.queryForList(
                "select step from tx_log where test_case = ? order by created_at, id",
                String.class,
                testCase);
    }
}
