package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="studs")
public class Students {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="sid")
	private Integer sid;
	
	@Column(name="sname")
	private String sname;
	
	@Column(name="semail")
	private String semail;
	
	@Column(name="spwd")
	private String spwd;
	
	@Column(name="smob")
	private String smob;
	
	
	public Students() {
		System.out.println("Default...");
	}


	public Integer getSid() {
		return sid;
	}


	public void setSid(Integer sid) {
		this.sid = sid;
	}


	public String getSname() {
		return sname;
	}


	public void setSname(String sname) {
		this.sname = sname;
	}


	public String getSemail() {
		return semail;
	}


	public void setSemail(String semail) {
		this.semail = semail;
	}


	public String getSpwd() {
		return spwd;
	}


	public void setSpwd(String spwd) {
		this.spwd = spwd;
	}


	public String getSmob() {
		return smob;
	}


	public void setSmob(String smob) {
		this.smob = smob;
	}


	@Override
	public String toString() {
		return "Students [sid=" + sid + ", sname=" + sname + ", semail=" + semail + ", spwd=" + spwd + ", smob=" + smob
				+ "]";
	}	
}
