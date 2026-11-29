import java.util.Locale; // Para formatar o valor em R$ no padrão brasileiro. RA: 25057244-2

// Classe executável com o roteiro de testes da avaliação. RA: 25057244-2
public class MainCloud {

    // main declara throws porque alocarContainer é checked; os erros tratados ficam no try-catch. RA: 25057244-2
    public static void main(String[] args) throws CapacidadeExcedidaException {

        // 1. Instancia o CloudManager. RA: 25057244-2
        CloudManager manager = new CloudManager();

        // 2. Instancia 1 Cliente. RA: 25057244-2
        Cliente cliente = new Cliente("111.222.333-44", "Wayne Enterprises");

        // 3. Instancia 1 Servidor (nasce desligado). RA: 25057244-2
        Servidor servidor = new Servidor("192.168.0.1", 16.0, 5.50);

        // 4. Registra o cliente e adiciona o servidor a ele. RA: 25057244-2
        manager.registrarCliente(cliente);
        manager.provisionarServidor(cliente, servidor);
        System.out.println("Cliente registrado e servidor provisionado.");

        // 5. Instancia 2 Containers diferentes. RA: 25057244-2
        Container c1 = new Container("C-01", "App Gotham", 10.0);
        Container c2 = new Container("C-02", "App Batcaverna", 8.0);

        // 6. Teste de falha UNCHECKED: servidor desligado. Sem try-catch de propósito (foi comentada abaixo após o teste). RA: 25057244-2
        // servidor.alocarContainer(c1); // PASSO 6

        // 7. Liga o servidor. RA: 25057244-2
        servidor.ligar();
        System.out.println("Servidor ligado.");

        // 8. Aloca o Container 1 (agora funciona). RA: 25057244-2
        servidor.alocarContainer(c1);
        System.out.println("Container " + c1.getId() + " alocado. RAM em uso: " + servidor.calcularRamEmUso() + " GB");

        // 9. Teste de falha CHECKED: 10.0 + 8.0 = 18.0 > 16.0, então captura e imprime de forma elegante. RA: 25057244-2
        try {
            servidor.alocarContainer(c2);
            System.out.println("Container " + c2.getId() + " alocado."); // Não deve executar. RA: 25057244-2
        } catch (CapacidadeExcedidaException e) {
            System.out.println(e.getMessage()); // Mostra só a mensagem, sem stack trace. RA: 25057244-2
        }

        // 10. Imprime a fatura ativa (esperado: 5.50). RA: 25057244-2
        System.out.println("Fatura ativa: R$ " + String.format(Locale.forLanguageTag("pt-BR"), "%.2f", manager.calcularFaturaAtiva(cliente)));
    }
}
