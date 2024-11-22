package Vlille.displayer;

import Vlille.Displayer;

/**
 * TerminalDisplayer class, display informations on the terminal
 */
public class TerminalDisplayer implements Displayer {

	/**
	 * Constructor of TerminalDisplayer
	 */
	public TerminalDisplayer() {
		//Nothing
	}
	
	@Override
	public void display(String msg) {
		System.out.println(msg);
	}

}
