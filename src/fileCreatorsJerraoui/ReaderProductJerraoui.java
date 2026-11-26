package fileCreatorsJerraoui;

import java.io.IOException;

public abstract class ReaderProductJerraoui {
	
	public abstract String [] leseAusDatei() throws IOException  ;
	public abstract void schliesseDatei() throws IOException;
	
	

}
