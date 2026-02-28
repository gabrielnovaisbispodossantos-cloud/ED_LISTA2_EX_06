package view;
import controller.metodos;
public class principal {

	public static void main(String[] args) {
		  metodos c = new metodos();

		  // Vetor com 10 posições
		  int v1[] = {1,2,3,4,5,6,7,8,9,10};

		  c.inverter(v1, 0, v1.length - 1);

		  System.out.println("Vetor com 10 posições invertido:");
		  for(int i = 0; i < v1.length; i++)
		  {
		   System.out.print(v1[i] + " ");
		  }

		  System.out.println("\n");

		  // Vetor com 11 posições
		  int v2[] = {1,2,3,4,5,6,7,8,9,10,11};

		  c.inverter(v2, 0, v2.length - 1);

		  System.out.println("Vetor com 11 posições invertido:");
		  for(int i = 0; i < v2.length; i++)
		  {
		   System.out.print(v2[i] + " ");
	}
	}}

