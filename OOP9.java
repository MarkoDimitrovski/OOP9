package oop9;

public class OOP9 {
	int dolzina, visina, sirina;
	
	public int getVolumen() {
		return (dolzina * visina * sirina);
	}
	
	
	OOP9() {
		dolzina = 2;
		visina = 3;
		sirina = 4;
	}
	
	OOP9(int d, int v, int s) {
		dolzina = d;
		visina = v;
		sirina = s;
	}

	public static void main(String[] args) {
		OOP9 kv = new OOP9();
		System.out.println("Volumen: "+kv.getVolumen());
		OOP9 kv2 = new OOP9(2, 2, 2);
		System.out.println("Volumen: "+kv2.getVolumen());
		
	}

}
