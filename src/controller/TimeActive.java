package controller;

public class TimeActive extends Time{

	private static Time tActive;
	
	public void startTimer(){
		startTimer2();
	}
	
	public void stopTimer(){
		if(t1.isRunning()){
			stopTimer1();
		}
		else{
			stopTimer2();		
		}
	}
	
	public static Time getLog(){
		if(tActive==null){
			tActive = new TimeActive();
		}
		return tActive;
	}
}
