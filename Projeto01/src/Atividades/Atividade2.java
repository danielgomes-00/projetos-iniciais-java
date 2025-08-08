package Atividades;

import java.util.Scanner;
import java.util.Random;

public class Atividade2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);   
        int eleitores = 0;
        int candidatoA = 0;
        int candidatoB = 0;
        int candidatoC = 0;
        double porCandidatoA,porCandidatoB,porCandidatoC;

        while (true) {
            System.out.print("DIGITE UM TÍTULO VÁLIDO PARA VOTAR:(para encerrar a votação digite um título inválido):\n");
            int tituloEleitor = leia.nextInt();

            if (tituloEleitor <= 0) {         	
            	int qntTotal = candidatoA+candidatoB+candidatoC;
            	porCandidatoA = candidatoA * 100 / (double)qntTotal;
            	porCandidatoB = candidatoB * 100 / (double)qntTotal;
            	porCandidatoC = candidatoC * 100 / (double)qntTotal;
                System.out.println("VOTAÇÕES ENCERRADA:");
                System.out.println("RESULTADOS:"); 
                System.out.println("QUANTIDADE DE ELEITORES:"+ qntTotal); 
                System.out.printf("CANDIDATO A: %d - PORCENTAGEM: %.2f\n", candidatoA, porCandidatoA);
                System.out.printf("CANDIDATO B: %d - PORCENTAGEM: %.2f\n", candidatoB, porCandidatoB);
                System.out.printf("CANDIDATO C: %d - PORCENTAGEM: %.2f\n", candidatoC, porCandidatoC);
                System.out.println("CANDIDATO VITORIOSO:");
                if (candidatoA > candidatoB && candidatoA > candidatoC) {
                    System.out.println("CANDIDATO A");
                }else if(candidatoB > candidatoA && candidatoB > candidatoC){
                	System.out.println("CANDIDATO B");
                }else if(candidatoC > candidatoA && candidatoC > candidatoB){
                	System.out.println("CANDIDATO C");
                }else {
                	System.out.println("EMPATE OU NENHUM VOTO REGISTRADO ! SERÁ FEITA OUTRA ELEIÇÃO AGUARDE NOTICIAS.");
                }
                break;
            }
            
            System.out.print("DIGITE O CANDIDATO QUE DESEJA VOTAR:\n");
            System.out.print("CANDIDATO A - 1\nCANDIDATO B - 2\nCANDIDATO C - 3\n");          
            String votar = leia.next();
            eleitores++;
            switch (votar) {
                case "1":
                	System.out.println("SEU VOTO FOI REGISTRADO NO SISTEMA !"); 
                    candidatoA++;
                    break;
                case "2":
                	System.out.println("SEU VOTO FOI REGISTRADO NO SISTEMA !\n"); 
                    candidatoB++;
                    break;
                case "3":
                	System.out.println("SEU VOTO FOI REGISTRADO NO SISTEMA !\n"); 
                    candidatoC++;
                    break;
                default:
                    System.out.println("VOTO INVÁLIDO, CANDIDATO NÃO EXISTE.");
                    eleitores--;
                    break;    
            	}
            }        
        }            	    						
	}


