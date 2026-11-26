package fileCreatorsJerraoui;

import java.io.IOException;

public class ConcreteTxtCreatorJerraoui extends ReaderCreatorJerraoui{

	@Override
	public ReaderProductJerraoui factoryMethod() throws IOException {
		
		return new ConcreteTxtProductJerraoui();
	}

}
