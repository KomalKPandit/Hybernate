package com.service;

import com.dao.HotelDao;

public class HotelService {
	public void insertData() {
		HotelDao hotelService = new HotelDao();
		hotelService.insertData();
	}
	public void updateData() {
		HotelDao hotelService = new HotelDao();
		hotelService.updateData();

}
	public void DeleteData() {
		HotelDao hotelService= new HotelDao();
		hotelService.deleteData();

}
	public void SingleGetData() {
		HotelDao hotelService =new HotelDao();
		hotelService.SingleGetData();
	}
}
	
