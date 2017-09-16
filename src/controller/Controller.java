package controller;

import java.util.HashMap;
import java.util.Map;

import utilities.Pair;
import utilities.Players;

/**
 * Controller Interface.
 */

public interface Controller {
	
	

	/**
	 * Set the turn Player
	 */
	void setPlayer(Players p);
	
	/**
	 * @return the Player turn
	 */
	Players getPlayer();
	
	void changePlayer();
	
}
