package Controller;

import br.edu.fateczl.pilhaStrings.*;

/*
 * 
 * 0 5 7 -4 3 5 -2 -1 10 4 3 -6 2 -9 1 -5
Fazer um algoritmo, em Java, u�lizando a biblioteca PilhaInt, inicializar uma pilha de inteiros e resolva conforme
as condições:
a. O vetor deve ser percorrido do primeiro ao úl�mo elemento
b. Caso seja um número posi�vo ou 0, fazer o push do valor
c. Caso seja um número nega�vo, fazer o pop de 2 valores, somá-los, fazer o push do número nega�vo
e o push do resultado da soma
d. Ao término do vetor, apresentar a quan�dade de valores presentes na pilha.
 * 
 */

public class Lista_3_exe2 {

	public Lista_3_exe2() {
		super();
	}
	
	
	public Pilha valores_pilha (Pilha minhaPilha) {
		
	try {
		
        /*
         * W
         * L
         * H
         * B
         * R
         * G
         * J
         */
		
		String w = minhaPilha.pop(); // W
		
		String var = minhaPilha.pop(); //L
		minhaPilha.pop(); //H
	
		String var2 = minhaPilha.pop(); //B
		
		System.out.printf("%s%s",minhaPilha.pop(), w); //R
		System.out.println("");
		String var3 = minhaPilha.pop(); //G
		minhaPilha.pop(); //J
		
		minhaPilha.push(var); //L
		minhaPilha.push(var2); //B
		minhaPilha.push("M"); 
		minhaPilha.push(var3); //G
		minhaPilha.push("K");
		
		
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
	return minhaPilha;
	
	}
}

