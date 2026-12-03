package business;

import java.io.BufferedReader;

import fileCreatorsJerraoui.*;
import ownUtil.ObservableVonJerraoui;
import ownUtil.ObserverVonJerraoui;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class BahnhoefeModel implements ObservableVonJerraoui{
	
	private Bahnhof bahnhof;
	private static BahnhoefeModel bahnhoefeModel;
	private BahnhoefeModel() {}
	public static BahnhoefeModel getInstance() {
		if(bahnhoefeModel == null) {
			bahnhoefeModel = new BahnhoefeModel();
		}
		return bahnhoefeModel;
	}
	
	private ArrayList<ObserverVonJerraoui> observers = new ArrayList<ObserverVonJerraoui>();

	public Bahnhof getBahnhof() {
		return bahnhof;
	}

	public void setBahnhof(Bahnhof bahnhof) {
		this.bahnhof = bahnhof;
		notifyObserversVonJerraoui();
	}
	
	public void leseAusDatei(String typ) throws IOException {
			
			ReaderCreatorJerraoui creator = null;
			
			if("csv".equals(typ)) {
				creator = new ConcreteCsvCreatorJerraoui();
			}
			else {
				creator = new ConcreteTxtCreatorJerraoui();
			}
			
			ReaderProductJerraoui reader = creator.factoryMethod();
			
		
			String[] zeile = reader.leseAusDatei();
			this.bahnhof = new Bahnhof(zeile[0], 
				zeile[1], 
				Integer.parseInt(zeile[2]), 
				Integer.parseInt(zeile[3]), 
				zeile[4].split("_"));
				reader.schliesseDatei();
				notifyObserversVonJerraoui();
		
	}
	
	public void schreibeBahnhoefeInCsvDatei() throws IOException {
		BufferedWriter aus 
		= new BufferedWriter(new FileWriter("BahnhoefeAusgabe.csv", true));
		aus.write(bahnhof.gibBahnhofZurueck(';'));
		aus.close();
	}
	
	
	
	
	@Override
	public void addObserverVonJerraoui(ObserverVonJerraoui obs) {
		observers.add(obs);
	}
	@Override
	public void removeObserverVonJerraoui(ObserverVonJerraoui obs) {
		observers.remove(obs);
	}
	@Override
	public void notifyObserversVonJerraoui() {
		for(ObserverVonJerraoui obs: observers) {
			obs.update();
		}
		
	} 

}
