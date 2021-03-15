package com.insura.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.insura.model.Responce;
import com.insura.model.Todo;
import com.insura.repos.TodoDao;
import com.insura.repos.TodoRepository;
import com.insura.service.TodoService;

@Service
public class TodoServiceImpl implements TodoService {

	@Autowired
	TodoRepository todoRepository;

	@Autowired
	TodoDao todoDao;

	@Override
	public Responce saveTodo(Todo todo) {
		try {
			Todo savedTodo = todoRepository.save(todo);
			if (savedTodo != null) {
				return new Responce(200, false, "Todo Saved Successfully");
			} else {
				return new Responce(400, true, "Failed to save Todo, Please Try Agian.");
			}
		} catch (Exception e) {
			return new Responce(500, true, "Internal Server Error");
		}
	}

	@Override
	public Responce updateTodo(Todo todo) {
		int status = todoDao.updateTodo(todo);
		if (status == 1) {
			return new Responce(200, false, "Updated Successfully");
		} else {
			return new Responce(400, true, "Updation failed.");
		}
	}

	@Override
	public Responce getAllTodos() {
		List<Todo> allTodos= todoDao.getAllTodos();
		System.out.println(allTodos);
		if (allTodos.size() > 0) {
			return new Responce(200, false, allTodos);
		} else {
			return new Responce(400, true, "No Recors Found.");
		}
	}

}
