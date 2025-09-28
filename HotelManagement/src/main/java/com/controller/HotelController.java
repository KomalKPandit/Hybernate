package com.controller;

import com.service.HotelService;

public class HotelController {
	
		public static void main(String[] args) {
			HotelService hotelService = new HotelService();
			hotelService.insertData();
		    //hotelService.updateData();
			//hotelService.DeleteData();
			//hotelService .SingleGetData();

}
}