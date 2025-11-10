package Etapa2;

import java.util.Arrays;
import java.util.Comparator;

public class OrdenarCandidatos {

    public static void ordenaCandidatosPorNome(Candidato[] candidatos) {
        Arrays.sort(candidatos, Comparator.comparing(Candidato::getNome));
    }

    public static void ordenaCandidatosPorVotos(Candidato[] candidatos) {
        Arrays.sort(candidatos, Comparator.comparingInt(Candidato::getIntencoesVotos).reversed());
    }

    public static void ordenaCandidatosPorPartido(Candidato[] candidatos) {
        Arrays.sort(candidatos, Comparator.comparing(Candidato::getPartido));
    }

    public static int pesquisaBinariaCandidatos(Candidato[] candidatos, String nomeProcurado) {
        int esquerda = 0;
        int direita = candidatos.length - 1;

        while (esquerda <= direita) {
            int meio = (esquerda + direita) / 2;
            int comparacao = candidatos[meio].getNome().compareToIgnoreCase(nomeProcurado);

            if (comparacao == 0) {
                return meio;
            } else if (comparacao < 0) {
                esquerda = meio + 1;
            } else {
                direita = meio - 1;
            }
        }

        return -1;
    }
}
