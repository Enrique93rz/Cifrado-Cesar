import java.util.*;
public class Cesar {
	String letras ="ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Cesar cesar = new Cesar();
		CifDescif cd = new CifDescif();
		int clave = 0;
		System.out.println("1. Cifrar");
		System.out.println("2. Descifrar");
		int opcion = sc.nextInt();
		sc.nextLine();
		switch(opcion) {
		
			case 1:
				System.out.println("Dame texto: ");
				String texto = sc.nextLine().toUpperCase();
				do {
					System.out.println("Dame la clave: ");
					clave = pedirNumero();
				}while(clave<=0);
				cd.cifrar(texto, clave);
				break;
			case 2:
				
				break;
			default:
				System.out.println("Opcion no valida");
				break;
		}
			
			
		

	}
	
	public static int pedirNumero() {
		Scanner sc = new Scanner(System.in);
		int clave = 0;
		try {
			
			clave=sc.nextInt();
			if(clave<0) {
				System.out.println("No puede ser negativo");
			}
		}catch(InputMismatchException e) {
			System.out.println("Solo se admiten numeros");
		}
		
		return  clave ;
	}

}
