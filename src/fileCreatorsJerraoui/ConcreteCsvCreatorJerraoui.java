package fileCreatorsJerraoui;

import java.io.IOException;

public class ConcreteCsvCreatorJerraoui extends ReaderCreatorJerraoui {

	@Override
	public ReaderProductJerraoui factoryMethod() throws IOException {
		
		return new ConcreteCsvProductJerraoui();
	}

}
