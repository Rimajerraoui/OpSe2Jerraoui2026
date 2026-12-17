package business;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;



class BahnhoefeTest {

	@Test
	void testKonstruktor1() {
		
		Bahnhof bahnhof = new Bahnhof ("Bochum Langendreer","Bochum",2,1990,new String [] {"RB","S"});
		BooleanSupplier nameStimmt = () -> "Bochum Langendreer".equals(bahnhof.getName());
		assertTrue(nameStimmt);
		
}
	
	@Test 
	void testKonstruktorOhneZugarten() {
		Throwable exc = assertThrows(IllegalArgumentException.class,()-> new Bahnhof("Bochum Langendreer","Bochum",2,1990,null));
	}

}
