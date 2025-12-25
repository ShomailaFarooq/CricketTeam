package com.demo.service;

import com.demo.exceptions.TeamNotFormedException;

public interface Service {

	void addData(int num);

	void displayTeam() throws TeamNotFormedException;

}
