package Etapa2;

import java.util.Random;
import java.util.Scanner;

public class PrincipalCandidatos {
    public static void main(String... args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);


        int tamanho = random.nextInt(100) + 1;
        Candidato[] candidatos = new Candidato[tamanho];


        String[] nomes = {"Alexandre", "Amanda", "Beatriz", "Gabriela", "Lucas", "Jorge", "Mariana", "Paulo", "Rafael"};
        String[] partidos = {"PSB", "PL", "PMDB", "PSDB", "PT", "PSD"};


        for (int i = 0; i < tamanho; i++) {
            String nome = nomes[random.nextInt(nomes.length)];
            String partido = partidos[random.nextInt(partidos.length)];
            int votos = random.nextInt(1000); // votos entre 0 e 999
            candidatos[i] = new Candidato(nome, partido, votos);
        }


        System.out.println("===========================================================================\n" +
                "                 RELATÓRIO DE VOTAÇÃO\n" +
                "===========================================================================\n" +
                "Nome                 Partido         Intenções de Votos\n" +
                "===========================================================================\n");


        OrdenarCandidatos.ordenaCandidatosPorNome(candidatos);
        System.out.println("Candidatos ordenados por nome:\n");
        for (Candidato c : candidatos) {
            System.out.println(c);
        }
        System.out.println("\nCandidatos ordenados por partido:\n");
        OrdenarCandidatos.ordenaCandidatosPorPartido(candidatos);
        for (Candidato c : candidatos) {
            System.out.println(c);
        }

        System.out.println("\nCandidatos ordenados por intenções de voto (decrescente):\n");
        OrdenarCandidatos.ordenaCandidatosPorVotos(candidatos);
        for (Candidato c : candidatos) {
            System.out.println(c);
        }


        System.out.println("\nPrimeiro candidato: " + candidatos[0]);
        System.out.println("Último candidato: " + candidatos[candidatos.length - 1]);


        System.out.print("\nInforme o nome do candidato para pesquisa: ");
        String nomePesquisado = scanner.nextLine();

        int posicao = OrdenarCandidatos.pesquisaBinariaCandidatos(candidatos, nomePesquisado);
        if (posicao >= 0) {
            System.out.println("[OK] Candidato encontrado na posição " + posicao + ": " + candidatos[posicao]);
        } else {
            System.out.println("[NOK] Candidato não encontrado.");
        }

        scanner.close();
    }
}
