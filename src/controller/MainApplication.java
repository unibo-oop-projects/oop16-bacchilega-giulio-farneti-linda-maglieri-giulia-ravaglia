package controller;

import com.sun.javafx.application.LauncherImpl;

import javafx.application.Application;
import javafx.application.Application.*;
import view.BoardLayout;
import view.MainMenu;
import view.SplashScreenLoader;

public class MainApplication {

    public static void main(final String[] args){

       LauncherImpl.launchApplication(MainMenu.class,SplashScreenLoader.class,args);
    }
}
