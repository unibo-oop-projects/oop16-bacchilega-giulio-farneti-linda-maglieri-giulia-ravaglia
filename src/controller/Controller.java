package controller;

import utilities.Players;

/**
 * Controller Interface.
 */

public interface Controller {

	/**
	 * Set the turn Player
	 */
	void setPlayer();
	
	/**
	 * @return the Player turn
	 */
	Players getPlayer();
	
}
