
package gui.guiMobilitaetsangebote;


import business.BahnhoefeModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonJerraoui;


public class MobilitaetsangeboteControl implements ObserverVonJerraoui {	
	private MobilitaetsangeboteView
 		mobilitaetsangeboteView;
	private BahnhoefeModel bahnhoefeModel;
	public MobilitaetsangeboteControl(Stage primaryStage){
 		this.bahnhoefeModel = BahnhoefeModel.getInstance(); 		
		this.mobilitaetsangeboteView 
		 	= new MobilitaetsangeboteView(this, primaryStage,
			bahnhoefeModel);
		this.bahnhoefeModel.addObserverVonJerraoui(this);
	}
	@Override
	public void update() {
		mobilitaetsangeboteView.zeigeBahnhoefeAn();
		
	}
}
