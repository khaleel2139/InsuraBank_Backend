package com.insura.mappers;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.insura.model.Todo;

@Component
public class TodoMapper implements RowMapper{

	@Override
	public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
		Todo todo = new Todo();
		todo.setTodo_id(rs.getLong("todo_id"));
		todo.setDescription(rs.getString("fld_todo_description"));
		todo.setTitle(rs.getString("fld_todo_title"));
		todo.setStartdate(rs.getDate("fld_todo_startdate"));
		todo.setEnddate(rs.getDate("fld_todo_enddate"));
		todo.setUserId(rs.getLong("fld_user_Id"));
		return todo;
	}

}
