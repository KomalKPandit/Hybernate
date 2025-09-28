package com.service;

import com.dao.LibraryDao;

public class LibraryService {
	public void insertData() {
		LibraryDao lib = new LibraryDao();
		lib .insertData();
	}
	public void updateData() {
		LibraryDao lib  = new LibraryDao();
		lib .updateData();

}
	public void DeleteData() {
		LibraryDao lib  = new LibraryDao();
		lib .deleteData();

}
	public void SingleGetData() {
		LibraryDao lib =new LibraryDao();
		lib .SingleGetData();
	}
}
	
