package com.example.todo.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.example.todo.model.Todo;

@Repository
public class TodoDao {
	private final JdbcTemplate jdbcTemplate;
	
	public TodoDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	private static class TodoRowMapper implements RowMapper<Todo> {
		public Todo mapRow(ResultSet rs, int rowNum) throws SQLException {
			Todo todo = new Todo();
			todo.setId(rs.getInt("id"));
			todo.setTitle(rs.getString("title"));
			todo.setCompleted(rs.getBoolean("completed"));
			return todo;
		}
	}
	
	public List<Todo> findAll() {
		String sql = "select * from todo";
		return jdbcTemplate.query(sql, new TodoRowMapper());
	}
	
	public void add(String title) {
		String sql = "insert into todo (title) values (?)";
		jdbcTemplate.update(sql, title);
	}
	
	public void delete(int id) {
		String sql = "delete from todo where id = ? ";
		jdbcTemplate.update(sql, id);
	}
	
	public void toggleCompleted(int id) {
		String sql = "update todo set completed = not completed where id = ?";
		jdbcTemplate.update(sql, id);
	}
	
	
}
