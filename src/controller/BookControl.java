package controller;
import view.*;
import view.RulesBook.RulesBookLoading;
public class BookControl implements BookControlInterface {
	
	private static BookControl BOOKCONTROLL ;// new BookControl();
	private static final RulesBookLoading RULESBOOK = RulesBookLoading.getLog(); 
	
	private static final int MAX_PAGE = 16;
	private static final int MIN_PAGE = 0;
	private int page = MIN_PAGE;
	
	private BookControl(){}
	/*TOGLIERE I TRY CATCH*/
	
	public void nextPage(){
		if(this.page < MAX_PAGE){		
			this.page++;
			RULESBOOK.openChapter(this.page);
		}
	}
	
	public void previousPage(){ 
		if(this.page<= MIN_PAGE){		
		}else{
			this.page--;
			RULESBOOK.openChapter(this.page);		
		}
	}
	
	public void setPage(int p){
		this.page=p;
		RULESBOOK.openChapter(this.page);	
	}
	
	
	
	public static synchronized BookControl getLog(){
		if(BOOKCONTROLL==null){
			BOOKCONTROLL=new BookControl();
		}
		return BOOKCONTROLL;
	}
}
