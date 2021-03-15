package com.insura.repos;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.insura.mappers.TodoMapper;
import com.insura.model.Todo;

@Repository
public class TodoDao {

	@Autowired
	JdbcTemplate jdbtemplate;
	
	public List<Todo> getAllTodos(){
		System.out.println();
//		var rowMapper = BeanPropertyRowMapper.newInstance(Todo.class);
		
		return jdbtemplate.query("select * from tbl_todos", new TodoMapper());
//		return JdbcTemplate.query("select * from tbl_todos", new BeanPropertyRowMapper<Todo>(Todo.class));
		
	}
	
	public int updateTodo(Todo todo) {
		
	return jdbtemplate.update("update tbl_todos set fld_todo_description= ?,fld_todo_title=?, fld_todo_startdate=?,fld_todo_enddate=?,fld_user_Id=? where todo_id = ?", 
			new Object[] {todo.getDescription(),todo.getTitle(), todo.getStartdate(), todo.getEnddate(), todo.getUserId(), todo.getTodo_id()});
	}
	
	
}
