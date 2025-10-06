package com.service;

import com.dao.StudentDao;

public class StudentService {
	public void insertData() {
		StudentDao std = new StudentDao();
		std .insertData();
	}
	public void updateData() {
		StudentDao std  = new StudentDao();
		std .updateData();

}
	public void DeleteData() {
		StudentDao std  = new StudentDao();
		std .deleteData();

}
	public void SingleGetData() {
		StudentDao std =new StudentDao();
		std .singleGetData();
	}
}
	
