package com.demo.dao;

import java.util.List;

import com.demo.beans.Player;
import com.demo.exceptions.PlayerAlreadyExistsException;
import com.demo.exceptions.TeamNotFormedException;

public interface DaoRepository {

	void addPlayer(Player player) throws PlayerAlreadyExistsException;

	List<Player> formTeam() throws TeamNotFormedException;

}
