package controller.setting;

public class TimeActive extends Time{

	//private static Time tActive;
	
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
	
	/*public static Time getLog(){
		if(tActive==null){
			tActive = new TimeActive();
		}
		return tActive;
	}*/
}
