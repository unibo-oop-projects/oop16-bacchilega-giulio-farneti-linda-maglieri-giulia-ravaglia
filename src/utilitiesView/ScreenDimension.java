package utilitiesView;
import javafx.stage.*;

public class ScreenDimension {
	
	public  static class ScreenDim {
		
		private static final double SCREEN_WIDTH = Screen.getPrimary().getBounds().getWidth();
		private static final double SCREEN_HEIGHT = Screen.getPrimary().getBounds().getHeight();
		
		private ScreenDim(){}
		
		public static double getWidth(){
			return SCREEN_WIDTH;
		}
		
		public static double getHeight(){
			return SCREEN_HEIGHT;
		}
	}

}
