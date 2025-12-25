package com.demo.comparators;

import java.util.Comparator;

import com.demo.beans.Player;


public class RankComparator implements Comparator<Player>{

	@Override
	public int compare(Player o1, Player o2) {
		return o1.getRanking()-o2.getRanking();
	}

}
