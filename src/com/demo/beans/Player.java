package com.demo.beans;

import java.util.Objects;

public class Player implements Comparable<Player>{
	private String name;
	private String category;
	private int ranking;
	
	//Default Constructor
	public Player() {
		name=new String();
		category=new String();
		ranking=0;
	}
	//parameterized constructor
	public Player(String name, String category, int ranking) {
		super();
		this.name = name;
		this.category = category;
		this.ranking = ranking;
	}

    //getter setter methods
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public int getRanking() {
		return ranking;
	}


	public void setRanking(int ranking) {
		this.ranking = ranking;
	}


	@Override
	public String toString() {
		return "Team [name=" + name + ", category=" + category + ", ranking=" + ranking + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(category, name, ranking);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Player other = (Player) obj;
		return Objects.equals(category, other.category) && Objects.equals(name, other.name) && ranking == other.ranking;
	}
	@Override
	public int compareTo(Player o) {
		return this.name.compareTo(o.name);
	}
	
	

}
