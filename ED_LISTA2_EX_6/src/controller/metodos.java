package controller;

public class metodos {
	public metodos () {
		super ();
	}
	public void inverter(int vetor[], int inicio, int fim)
	 {
	  // Caso base
	  if(inicio >= fim)
	  {
	   return;
	  }

	  // Troca os valores
	  int aux = vetor[inicio];
	  vetor[inicio] = vetor[fim];
	  vetor[fim] = aux;

	  // Chamada recursiva
	  inverter(vetor, inicio + 1, fim - 1);
	
	 }
    }