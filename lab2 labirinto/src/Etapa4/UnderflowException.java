package Etapa4;

public class UnderflowException extends RuntimeException {
    public UnderflowException() {
        super("Estrutura vazia (underflow)");
    }
}
