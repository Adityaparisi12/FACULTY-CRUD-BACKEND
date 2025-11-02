package com.klef.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="faculty_table")
public class Faculty {
	@Id
	private String fid;
	
	private String fname;
	
	private String fsalary;
	
	private String contact;

	public String getFid() {
		return fid;
	}

	public void setFid(String fid) {
		this.fid = fid;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getFsalary() {
		return fsalary;
	}

	public void setFsalary(String fsalary) {
		this.fsalary = fsalary;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}
	

}
