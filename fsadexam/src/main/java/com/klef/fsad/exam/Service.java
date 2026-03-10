package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="service")

public class Service {
	@Id
	 private int id;
	 private String name;
	 private String date;
	 private String status;
	 public int getId() {
		 return id;
	 }
	 public void setId(int id) {
		 this.id = id;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public String getDate() {
		 return date;
	 }
	 public void setDate(String date) {
		 this.date = date;
	 }
	 public String getStatus() {
		 return status;
	 }
	 public void setStatus(String status) {
		 this.status = status;
	 }
	 
	 public Service(int id, String name, String date, String status) {
		super();
		this.id = id;
		this.name = name;
		this.date = date;
		this.status = status;
	}
	 
	 public Service() {
		super();
		// TODO Auto-generated constructor stub
	}
	 @Override
	 public String toString() {
		return "Service [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
	 }
}
