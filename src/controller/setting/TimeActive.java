package controller.setting;

public class TimeActive extends Time{

	public TimeActive(){}
	
	public void startTimer(){
		startTimer2();
	}
	
	public void stopTimer(){
		if(t1IsRunning()){
		    stopTimer1();
		}
		else{
		    stopTimer2();		
		}
	}
	
	
}
