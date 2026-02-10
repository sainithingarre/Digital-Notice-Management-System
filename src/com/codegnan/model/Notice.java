package com.codegnan.model;

public class Notice {
	
	private int id;
	private String title;
	private String category;
	private String message;
	
	public Notice() {
		super();
	}

	public Notice(int id, String title, String category, String message) {
		super();
		this.id = id;
		this.title = title;
		this.category = category;
		this.message = message;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "Notice [id=" + id + ", title=" + title + ", category=" + category + ", message=" + message + "]";
	}

}
