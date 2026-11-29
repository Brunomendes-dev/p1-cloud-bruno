// Exceção UNCHECKED (RuntimeException): não exige try-catch nem throws. RA: 25057244-2
public class ServidorOfflineException extends RuntimeException {

    // Recebe a mensagem e repassa para a superclasse. RA: 25057244-2
    public ServidorOfflineException(String msg) {
        super(msg);
    }
}
