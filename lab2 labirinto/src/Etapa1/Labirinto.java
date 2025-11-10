package Etapa1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Labirinto {
    private final char PAREDE = 'X';
    private final char CAMINHO_ABERTO = ' ';
    private final char SAIDA = 'D';
    private final char CAMINHO_SOLUCAO = '#';
    private char[][] labirinto;

    public void criaLabirinto(String filename) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String linha;
            int linhas = 0;
            int colunas = 0;

            while ((linha = br.readLine()) != null) {
                linhas++;
                colunas = Math.max(colunas, linha.length());
            }
            br.close();

            if (linhas == 0 || colunas == 0) {
                labirinto = null;
                return;
            }

            labirinto = new char[linhas][colunas];

            br = new BufferedReader(new FileReader(filename));
            int i = 0;
            while ((linha = br.readLine()) != null) {
                for (int j = 0; j < linha.length(); j++) {
                    labirinto[i][j] = linha.charAt(j);
                }
                for (int j = linha.length(); j < colunas; j++) {
                    labirinto[i][j] = ' ';
                }
                i++;
            }
            br.close();

        } catch (IOException e) {

            labirinto = null;
        }
    }






    public boolean percorreLabirinto() {
        if (labirinto == null) {
            return false;
        }
        return resolverLabirinto(0, 0);
    }

    private boolean resolverLabirinto(int x, int y) {
        if (x < 0 || y < 0 || x >= labirinto.length || y >= labirinto[0].length) {
            return false;
        }
        if (labirinto[x][y] == SAIDA) {
            return true;
        }
        if (labirinto[x][y] != CAMINHO_ABERTO) {
            return false;
        }

        labirinto[x][y] = CAMINHO_SOLUCAO;

        if (resolverLabirinto(x + 1, y) ||
                resolverLabirinto(x - 1, y) ||
                resolverLabirinto(x, y + 1) ||
                resolverLabirinto(x, y - 1)) {
            return true;
        }

        labirinto[x][y] = CAMINHO_ABERTO;
        return false;
    }

    public void imprimeLabirinto() {
        if (labirinto == null) {
            System.out.println("Labirinto não carregado.");
            return;
        }
        for (char[] linha : labirinto) {
            for (char c : linha) {
                System.out.print(c);
            }
            System.out.println();
        }
    }
}