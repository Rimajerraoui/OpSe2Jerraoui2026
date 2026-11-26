package fileCreatorsJerraoui;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteTxtProductJerraoui extends ReaderProductJerraoui {
	private BufferedReader br ;
	
	
	public ConcreteTxtProductJerraoui() throws FileNotFoundException {
		br = new BufferedReader(new FileReader("Bahnhof.txt"));
		
	}

	@Override
	public String[] leseAusDatei() throws IOException {
		String [] ergebnisZeile = new String [5];
		String zeile = br.readLine();
		int i = 0;
		while(i<ergebnisZeile.length) {
			ergebnisZeile[i] = zeile;
			zeile = br.readLine();
			i++;
			
		}
		return ergebnisZeile;
	}

	@Override
	public void schliesseDatei() throws IOException {
		br.close();		
	}

}
