package controller;

public class TimeDisabled extends Time{

	private static Time tDisabled;
	
	private TimeDisabled(){}
	
	public void startTimer(){}
		
	public void stopTimer(){}
	
	public static Time getLog(){
		if(tDisabled==null){
			tDisabled = new TimeDisabled();
		}
		return tDisabled;
	}
}
