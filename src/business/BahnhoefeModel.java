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
	
	private ArrayList<Bahnhof> bahnhoefe = new ArrayList<>();
	private static BahnhoefeModel bahnhoefeModel;
	private BahnhoefeModel() {}
	public static BahnhoefeModel getInstance() {
		if(bahnhoefeModel == null) {
			bahnhoefeModel = new BahnhoefeModel();
		}
		return bahnhoefeModel;
	}
	
	private ArrayList<ObserverVonJerraoui> observers = new ArrayList<ObserverVonJerraoui>();

	public ArrayList<Bahnhof> getBahnhoefe() {
		return bahnhoefe;
	}

	public void addBahnhof(Bahnhof bahnhof) {
		this.bahnhoefe.add(bahnhof);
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
			reader.schliesseDatei();
			addBahnhof(new Bahnhof(zeile[0], 
				zeile[1], 
				Integer.parseInt(zeile[2]), 
				Integer.parseInt(zeile[3]), 
				zeile[4].split("_")));
				
				
		
	}
	
	public void schreibeBahnhoefeInCsvDatei() throws IOException {
		BufferedWriter aus 
		= new BufferedWriter(new FileWriter("BahnhoefeAusgabe.csv", true));
		for(Bahnhof bahnhof : bahnhoefe) {
			aus.write(bahnhof.gibBahnhofZurueck(';'));
		}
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
