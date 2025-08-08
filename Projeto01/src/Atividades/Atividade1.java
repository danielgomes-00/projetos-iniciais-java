package Atividades;

import java.util.Random;

public class Atividade1 {

	public static void main(String[] args) {
		double valorCarro, valorMoto, valorCaminhao;
		double porCarro, porMoto, porCaminhao;
		double arrecadadoCarro, arrecadadoMoto, arrecadadoCaminhao, arrecadadoTotal;
		
		valorCarro = 10.85;
		valorMoto =  4.32;
		valorCaminhao = 54.98;
		
		int carro = 0;
		int moto = 0;
		int caminhao = 0;
		
		for (int pedagio = 0; pedagio < 300; pedagio++) {
			Random veiculo = new Random();
			int totalPedagio = veiculo.nextInt(3)+1;	
			switch (totalPedagio) {
            case 1:
                carro++;
                break;
            case 2:
                moto++;
                break;
            case 3:            	
                caminhao++;
                break;
				}		
		}
		
		porCarro = (carro / (double) 300) * 100;
		porMoto = (moto / (double) 300) * 100;
		porCaminhao = (caminhao / (double) 300) * 100;
		
		System.out.println("NÚMEROS DE VEICULOS:\n");
		System.out.printf("CARROS: %d - PORCENTAGEM: %.2f\n", carro, porCarro);
		System.out.printf("MOTOS: %d - PORCENTAGEM: %.2f\n", moto, porMoto);
		System.out.printf("CAMINHÕES: %d - PORCENTAGEM: %.2f\n", caminhao, porCaminhao);
		
		arrecadadoCarro = carro * valorCarro;
		arrecadadoMoto = moto * valorMoto;
		arrecadadoCaminhao = caminhao * valorCaminhao;
		arrecadadoTotal = arrecadadoCarro+arrecadadoMoto+arrecadadoCaminhao;
		
		System.out.println("\nVALOR ARRECADADO:\n");
		System.out.printf("CARROS: %.2fR$\n", arrecadadoCarro);
		System.out.printf("MOTOS: %.2fR$\n", arrecadadoMoto);
		System.out.printf("CAMINHÕES: %.2fR$\n", arrecadadoCaminhao);
		System.out.printf("VALOR TOTAL ARRECADADO: %.2fR$\n", arrecadadoTotal);
		
	}
}
