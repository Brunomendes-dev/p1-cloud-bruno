// Exceção CHECKED (Exception): o compilador obriga tratar ou declarar com throws. RA: 25057244-2
public class CapacidadeExcedidaException extends Exception {

    // Recebe a mensagem e repassa para a superclasse. RA: 25057244-2
    public CapacidadeExcedidaException(String msg) {
        super(msg);
    }
}
