package view;

import com.sun.javafx.application.LauncherImpl;


public class MainLoading {
	public static void main(String[] args) {
		LauncherImpl.launchApplication(MainMenu.class, SplashScreenLoader.class, args);
	}
}
