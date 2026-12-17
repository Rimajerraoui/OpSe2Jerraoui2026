package main;

import gui.BahnhoefeAnwendungssystem;
import gui.guiBahnhoefe.BahnhoefeControl;
import gui.guiMobilitaetsangebote.MobilitaetsangeboteControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new BahnhoefeControl(primaryStage);
		Stage fensterBanhoefe = new Stage ();
		new MobilitaetsangeboteControl (fensterBanhoefe);
	}	
	
	public static void main(String[] args){
		launch(args);
		
		// Bochum Langendreer Bochum 2 1990 RB S 
	}
}
