package fileCreatorsJerraoui;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteCsvProductJerraoui extends ReaderProductJerraoui {
	private BufferedReader br ;
	
	public ConcreteCsvProductJerraoui() throws IOException {
		br = new BufferedReader(new FileReader("Bahnhof.csv"));
	}

	@Override
	public String[] leseAusDatei() throws IOException {
		
		return br.readLine().split(";");
	}

	@Override
	public void schliesseDatei() throws IOException {
		
		
	}

}
