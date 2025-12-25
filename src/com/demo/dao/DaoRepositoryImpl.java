package com.demo.dao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


import com.demo.beans.Player;
import com.demo.comparators.RankComparator;
import com.demo.exceptions.PlayerAlreadyExistsException;
import com.demo.exceptions.TeamNotFormedException;


public class DaoRepositoryImpl implements DaoRepository {
private List<Player> pList; //instance variable declaration
	

	//Default constructor to create ArrayList of players
	public DaoRepositoryImpl()
	{
		pList = new ArrayList<Player>(); //initialization
		//hard coded values 
		pList.add(new Player("sachin","batsman",1));
		pList.add(new Player("dhoni","all rounder",2));
		pList.add(new Player("virat","bowler",3));
	}
	
	@Override
	public void addPlayer(Player player) throws PlayerAlreadyExistsException {
		for(Player p:pList)
		{
			if(p.compareTo(player)==0)
				throw new PlayerAlreadyExistsException();
		}
		this.pList.add(player);
	}

	@Override
	public List<Player> formTeam() throws TeamNotFormedException {
		int i=0;
	
		List<Player> plist1=new ArrayList<>();
		Collections.sort(pList,new RankComparator());
		if(pList.size()<11)
			throw new TeamNotFormedException("Team Not Formed, Please Add More players!");
		else {
		do {
		for(Player p:pList) 
			 {
				for(int j=0;j<3;j++)
					{if(p.getCategory().equalsIgnoreCase("batsman"));
				plist1.add(p);
				i++;}
				for(int j=0;j<3;j++) {
					if(p.getCategory().equalsIgnoreCase("bowler"));
				plist1.add(p);
				i++;}
				for(int j=0;j<3;j++) {
					if(p.getCategory().equalsIgnoreCase("wicket keeper"));
				plist1.add(p);
				i++;}
				plist1.add(p);
				i++;
			}
		}while(i<11);
		}
		if(plist1.size()>0)
			  return plist1;
		throw new TeamNotFormedException("Team Not Formed");
		
		
	}
	

}
