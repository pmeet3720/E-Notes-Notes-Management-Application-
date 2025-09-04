package com.royal.bean;

import java.sql.Date;

public class UserNoteBean {
	
	private int id;
	private String title = null;
	private String description = null;
	private int userid;
	private Date notedate = null;
	
	public UserNoteBean() {
		
	}

	public UserNoteBean(String title, String description, int userid) {
		this.title = title;
		this.description = description;
		this.userid = userid;
	}

	public UserNoteBean(int id, String title, String description, int userid) {
		this.id = id;
		this.title = title;
		this.description = description;
		this.userid = userid;
	}

	public UserNoteBean(int id, String title, String description, int userid, Date notedate) {
		this.id = id;
		this.title = title;
		this.description = description;
		this.userid = userid;
		this.notedate = notedate;
	}

	public Date getNotedate() {
		return notedate;
	}

	public void setNotedate(Date notedate) {
		this.notedate = notedate;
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

}
