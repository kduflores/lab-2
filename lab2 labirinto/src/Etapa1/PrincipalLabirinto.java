package Etapa1;

public class PrincipalLabirinto {
    public static void main(String[] args) {
        Labirinto labirinto = new Labirinto();
        labirinto.criaLabirinto("labirinto.txt");

        labirinto.criaLabirinto("src/Etapa1/labirinto.txt");

        labirinto.imprimeLabirinto();

        boolean encontrouSaida = labirinto.percorreLabirinto();

        System.out.println("\nLabirinto Após a Busca:");
        labirinto.imprimeLabirinto();

        if (encontrouSaida) {
            System.out.println("Solução encontrada!");
        } else {
            System.out.println("Nenhuma solução encontrada.");
        }
    }
}