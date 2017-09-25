package controller.RulesBook;
import view.*;
import view.RulesBook.PageWarning;
import view.RulesBook.RulesBookLoading;

public final class BookControl implements BookControlInterface {
	
	private static BookControl bookControl=null;
	private static final RulesBookLoading RULESBOOK = RulesBookLoading.getLog(); 
	private static final PageWarning PAGE_NOT_FOUND = PageWarning.getLog();
	private static final String FIRST_PAGE = "WARNING :\n THIS IS THE FIRST PAGE";
	private static final String END_PAGE = "WARNING :\n THIS IS THE LAST PAGE";
	
	
	private static final int MAX_PAGE = 16;
	private static final int MIN_PAGE = 0;
	private int page = MIN_PAGE;
	
	private BookControl(){}
	
	
	public void nextPage(){
	    if(this.page < MAX_PAGE){		
	        this.page++;
		RULESBOOK.openChapter(this.page);
	    }else{
	        PAGE_NOT_FOUND.display(FIRST_PAGE);
	        
	    }
	}
	
	public void previousPage(){ 
	    if(this.page > MIN_PAGE){		
		this.page--;
		RULESBOOK.openChapter(this.page);		
	    }else{
	        PAGE_NOT_FOUND.display(END_PAGE);
	    }
	}
	
	public void setPage(int p){
	    this.page=p;
	    RULESBOOK.openChapter(this.page);	
	}
	
	public void resetPage(){
	    this.page=MIN_PAGE;
	}
	
	
	
	public static synchronized BookControl getLog(){
		if(bookControl==null){
		    bookControl=new BookControl();
		}
		return bookControl;
	}
}
