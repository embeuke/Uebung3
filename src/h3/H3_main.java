package h3;

public class H3_main {

	public static void main(String[] args) {
		
		int max = 5;
		int fix = 2;
		int wartend = 2;
		boolean istvoll;
		
		System.out.println("Startwerte:");
		System.out.println("max = " +max +" fix = " +fix +" wartend = " +wartend);

		while (fix < max && wartend > 0) {
			
			fix ++;
			wartend --;
			
		}
		
		if (fix == max) {
			
			istvoll = true;
			
		} else {
			
			istvoll = false;
			
		}
		
		System.out.println("Nach Abschluss des Programms");
		System.out.println("max = " +max +" fix = " +fix +" wartend = " +wartend +" istvoll = " +istvoll);

	}

}
