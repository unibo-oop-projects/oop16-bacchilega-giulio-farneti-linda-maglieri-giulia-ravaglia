package controller;
import view.*;
public class BookControl implements BookControlInterface {
	
	private static final BookControl BOOKCONTROLL = new BookControl();
	private static final RulesBook RULESBOOK = RulesBook.getLog(); 
	private static final int MAX_PAGE = 17;
	private static final int MIN_PAGE = 0;
	private int page = MIN_PAGE;
	
	private BookControl(){}
	/*TOGLIERE I TRY CATCH*/
	
	public void nextPage(){
		if(this.page>=17){		
		}else{
			this.page++;
			try {
				RULESBOOK.openCapter(this.page);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public void previousPage(){ 
		if(this.page<=1){		
		}else{
			this.page--;
			try {
				RULESBOOK.openCapter(this.page);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public void setPage(int p){
		this.page=p;
		try {
			RULESBOOK.openCapter(this.page);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	public static BookControl getLog(){
		return BOOKCONTROLL;
	}
}
