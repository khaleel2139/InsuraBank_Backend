package com.insura.model;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "tbl_todos")
public class Todo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long todo_id;
	
	@NotEmpty(message = "Title should not be empty")
	@Size(min = 5, max = 30, message = "Title must be between 5 to 30 characters")
	@Column(name = "fld_todo_title")
	private String title;
	
	@NotEmpty(message = "Description should not be empty")
	@Size(min = 5, max = 500, message = "Title must be between 5 to 30 characters")
	@Column(name = "fld_todo_description")
	private String description;
	
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Please provide Start date.")
    @Column(name = "fld_todo_startdate")
    private Date startdate;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Please provide End date.")
    @Column(name = "fld_todo_enddate")
    private Date enddate;
	
    @Column(name = "fld_userId")
    private Long userId;

	public Todo() {
	}

	public Todo(long todo_id,
			@NotEmpty(message = "Title should not be empty") @Size(min = 5, max = 30, message = "Title must be between 5 to 30 characters") String title,
			@NotEmpty(message = "Description should not be empty") @Size(min = 5, max = 500, message = "Title must be between 5 to 30 characters") String description,
			@NotNull(message = "Please provide Start date.") Date startdate,
			@NotNull(message = "Please provide End date.") Date enddate, Long userId) {
		super();
		this.todo_id = todo_id;
		this.title = title;
		this.description = description;
		this.startdate = startdate;
		this.enddate = enddate;
		this.userId = userId;
	}

	public long getTodo_id() {
		return todo_id;
	}

	public void setTodo_id(long todo_id) {
		this.todo_id = todo_id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getStartdate() {
		return startdate;
	}

	public void setStartdate(Date startdate) {
		this.startdate = startdate;
	}

	public Date getEnddate() {
		return enddate;
	}

	public void setEnddate(Date enddate) {
		this.enddate = enddate;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	@Override
	public String toString() {
		return "Todo [todo_id=" + todo_id + ", title=" + title + ", description=" + description + ", startdate="
				+ startdate + ", enddate=" + enddate + ", userId=" + userId + "]";
	}
	
	
    
    
}
