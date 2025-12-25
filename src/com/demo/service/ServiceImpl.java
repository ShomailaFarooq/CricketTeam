package com.demo.service;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

import com.demo.beans.Player;
import com.demo.dao.DaoRepository;
import com.demo.dao.MyFactory;
import com.demo.exceptions.TeamNotFormedException;

public class ServiceImpl implements Service {

	private DaoRepository objectDao;
	
	public ServiceImpl(int factory) {
		objectDao = (DaoRepository) MyFactory.getDao(factory);
		
	}

	@Override
	public void addData(int num) {
		Scanner sc=new Scanner(System.in);
		while(num!=0)
		{
			try {
				System.out.print("Enter name player => ");
				String name = sc.next();
				System.out.println("Enter category => Batsman/Bowler/All Rounder/Wicket Keeper ");
				String category=sc.next();
				System.out.print("Enter rank => ");
				int rank= sc.nextInt();
				objectDao.addPlayer(new Player(name,category,rank));
				num=num-1;
				break;
			}
			catch(InputMismatchException exp){
				System.out.println("Incorrect entry! Please start again!");
				sc.next();
			}
			catch(Exception exp){
				System.out.println(exp.getMessage());
				break;
			}
		}
		
	}

	@Override
	public void displayTeam() throws TeamNotFormedException {
		List<Player> players= objectDao.formTeam();
		Stream.of(players).forEach(player -> {System.out.println(player);});
		
	}

}
