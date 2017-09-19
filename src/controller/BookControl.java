package controller;
import view.*;
public class BookControl implements BookControlInterface {
	
	private static final BookControl BOOKCONTROLL = new BookControl();
	private static final RulesBook RULESBOOK = RulesBook.getLog(); 
	private static final int MAX_PAGE = 17;
	private static final int MIN_PAGE = 0;
	private int page = MIN_PAGE;
	
	private BookControl(){}
	
	
	public void nextPage(){
		if(this.page>=17){		
		}else{
			this.page++;
			RULESBOOK.openCapter(this.page);
		}
	}
	
	public void previousPage(){
		if(this.page<=1){		
		}else{
			this.page--;
			RULESBOOK.openCapter(this.page);
		}
	}
	
	public void setPage(int p){
		this.page=p;
		RULESBOOK.openCapter(this.page);
	}
	
	
	
	public BookControl getLog(){
		return BOOKCONTROLL;
	}
}
