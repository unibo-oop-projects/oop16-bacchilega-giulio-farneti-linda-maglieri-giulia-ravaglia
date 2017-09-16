package controller;

import view.Scacchiera;

public class Application {
	public Application(){}
	
	public static void main(String[] args) {
		Controller cc = new ControllerImp();
		Scacchiera scach = new Scacchiera();
		scach.launch(args);
		
	}
	
}
