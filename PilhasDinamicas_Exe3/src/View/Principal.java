package View;

import br.edu.fateczl.pilhaStrings.*;
import Controller.Lista_3_exe2;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
        Lista_3_exe2 controller = new Lista_3_exe2();

        Pilha minhaPilha = new Pilha();
        
        String vetor [] = {"J", "G", "R", "B", "H", "L", "W"};
        
        for(int i = 0; i < vetor.length ; i++) {
        	minhaPilha.push(vetor[i]);
        }
        
        Pilha pilhaRequerida = controller.valores_pilha(minhaPilha);
        

        try {
            System.out.println("Quantidade de valores na pilha: " + pilhaRequerida.size());
            System.out.println("------------------------------------");

            while (!minhaPilha.isEmpty()) {
                System.out.println(minhaPilha.pop());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
	}

}
