package com.gurjeet.demoSpringJDBC.repository;

import com.gurjeet.demoSpringJDBC.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class EmployeeRepo {

    @Autowired
    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(Employee e) {
        String sql =
                "INSERT INTO employee (empid, ename, esalary, department) VALUES (?, ?, ?, ?)";

        int update = jdbc.update(
                sql,
                e.getEid(),
                e.getEname(),
                e.getEsalary(),
                e.getEdepartment()
        );

        System.out.println("Employee Added in the DB-Row Affected: " + update);
    }
    public List<Employee> findAll() {
        String sql = "Select * from employee";
        RowMapper<Employee> rowMapper = (rs, rowNum) -> {

                Employee e = new Employee();
                e.setEid(rs.getInt("empid"));
                e.setEname(rs.getString("ename"));
                e.setEsalary(rs.getString("esalary"));
                e.setEdepartment(rs.getString("department"));
                return e;

            };

        List<Employee> allRows = jdbc.query(sql,rowMapper);
        return allRows;
    }
}
