package com.demo.dao;

public class MyFactory {

	public static DaoRepository getDao(int factory) {
		
		return new DaoRepositoryImpl();
	}

}
