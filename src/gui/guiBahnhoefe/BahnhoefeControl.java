package gui.guiBahnhoefe;

import java.io.IOException;

import business.BahnhoefeModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonJerraoui;

public class BahnhoefeControl implements ObserverVonJerraoui{
	
	private BahnhoefeModel bahnModel;
	private BahnhoefeView bahnView;
	
	
	public BahnhoefeControl(Stage primaryStage) {
		
		this.bahnModel = BahnhoefeModel.getInstance();
		this.bahnModel.addObserverVonJerraoui(this);
		this.bahnView = new BahnhoefeView(this,primaryStage,bahnModel);
		
	}
	
	
	public void leseAusDatei(String typ){
		try {
      		if("csv".equals(typ) || "txt".equals(typ)){
      			bahnModel.leseAusDatei(typ);
      			//bahnView.zeigeInformationsfensterAn(
      	  	   		//	"Der Bahnhof wurde gelesen!");
      		}else {
      			
      			bahnView.zeigeInformationsfensterAn(
    	   				"Noch nicht implementiert!");
    	   		}
    		}
    		catch(IOException exc){
    			exc.printStackTrace();
    			bahnView.zeigeFehlermeldungsfensterAn(
    				"IOException beim Lesen!");
    		}
    		catch(Exception exc){
    			exc.printStackTrace();
    			bahnView.zeigeFehlermeldungsfensterAn(
    				"Unbekannter Fehler beim Lesen!");
    		}
	}
	
	public void schreibeBahnhoefeInCsvDatei() {
		try {
			bahnModel.schreibeBahnhoefeInCsvDatei();
			bahnView.zeigeInformationsfensterAn("Die Bahnhoefe wurden gespeichert!");
		
	   			
		}	
		catch(IOException exc){
			bahnView.zeigeFehlermeldungsfensterAn(
				"IOException beim Speichern!");
		}
		catch(Exception exc){
			bahnView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Speichern!");
		}
		
	}


	@Override
	public void update() {
		bahnView.zeigeBahnhoefeAn();
		
	}
	
	
	

}
