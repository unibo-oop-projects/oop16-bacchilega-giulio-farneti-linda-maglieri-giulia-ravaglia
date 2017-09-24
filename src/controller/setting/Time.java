package controller.setting;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;

import javax.swing.Timer;

import javafx.application.Platform;
import view.TopBox;


public abstract class Time {
	private static final int MINUTI = 1;
	private static final long DURATION = (60000 * MINUTI);
	
	private Timer t1;
	private Timer t2;
	//private long duration = DURATION;
	
	private long startTime1=-1; 
	private boolean init1=true;
	private long now1;
	private long clockTime1;
	private long stop1;
	
	private long startTime2=-1; 
	private boolean init2=true;
	private long now2;
	private long clockTime2;
	private long stop2;
	
	public Time(){
		t1 = new Timer(100,new ActionListener(){
        	public void actionPerformed(ActionEvent e){
        		if(startTime1<0){
        			startTime1 = System.currentTimeMillis();
        		}
        		now1 = System.currentTimeMillis();
        		clockTime1 = now1 - startTime1;       		
        		if(clockTime1 >= DURATION){
        			clockTime1=DURATION;
        			t1.stop();
        			//VIEW O CONTROLLARE /*MESAGGIO SCONFITTA*/
        		}
        		/*try {
        		    Thread.sleep(1000);
        		} catch (InterruptedException e1) {
        		    e1.printStackTrace();
                        }*/
        		SimpleDateFormat df = new SimpleDateFormat("mm:ss");
        		Platform.runLater(new Runnable(){

                            @Override
                            public void run() {
                            
                                TopBox.getLog().setTextWhite(df.format(DURATION - clockTime1)); 
                            }
                                    
                         });
        		
        		
        		//TopBox.getLog().setTextWhite(df.format(DURATION - clockTime1));	
        		//System.out.println("P1 "+ df.format(DURATION - clockTime1));	
        	}       		
		});	
		
		
		
		t2 = new Timer(100,new ActionListener(){
        	public void actionPerformed(ActionEvent e){
        		if(startTime2<0){
        			startTime2 = System.currentTimeMillis();
        		}
        		now2 = System.currentTimeMillis();
        		clockTime2 = now2 - startTime2;
        		if(clockTime2 >= DURATION){
        			clockTime2=DURATION;
        			t2.stop();
        			//VIEW O CONTROLLARE /*MESAGGIO SCONFITTA*/			
        		}
        		try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e1) {
                               e1.printStackTrace();
                        }
        		SimpleDateFormat df = new SimpleDateFormat("mm:ss");     
        		Platform.runLater(new Runnable(){

                            @Override
                            public void run() {
                                // TODO Auto-generated method stub
                                TopBox.getLog().setTextBlack(df.format(DURATION - clockTime2)); 
                            }
                                    
                                });
        	}
		});	
	}
	public abstract void startTimer();
	
	public abstract void stopTimer();
	
	
	
	
	protected void startTimer1(){
		if(!t1.isRunning() && init1){
			init1=false;
			startTime1=-1;
			t1.start();
		}else{
			startTime1 = System.currentTimeMillis() - stop1 + startTime1;
			t1.start();
		}
	}
	
	protected void startTimer2(){
		if(!t2.isRunning() && init2){
			init2=false;
			startTime2=-1;
			t2.start();
		}else{
			startTime2 = System.currentTimeMillis() - stop2 + startTime2;
			t2.start();
		}	
	}
	
	protected void stopTimer1(){
		stop1=System.currentTimeMillis();
		t1.stop();
		startTimer2();
	}
	
	protected void stopTimer2(){
		stop2=System.currentTimeMillis();
		t2.stop();
		startTimer1();
	}
	
	protected boolean t1IsRunning(){
		return t1.isRunning();
	}
	
	
	

}
