import java.util.HashMap; // Map baseado em Hash (alta performance). RA: 25057244-2
import java.util.HashSet; // Set sem duplicação e sem ordem. RA: 25057244-2
import java.util.Map;     // Interface Map. RA: 25057244-2
import java.util.Set;     // Interface Set. RA: 25057244-2

// Banco de dados principal: Cliente (chave) -> conjunto de Servidores (valor). RA: 25057244-2
public class CloudManager {

    // Instanciado na declaração com HashMap (implementação baseada em Hash). RA: 25057244-2
    private Map<Cliente, Set<Servidor>> bancoDeDados = new HashMap<>();

    // Construtor vazio conforme UML (o mapa já nasce inicializado). RA: 25057244-2
    public CloudManager() {
    }

    // Registra o cliente com um conjunto vazio de servidores. RA: 25057244-2
    public void registrarCliente(Cliente c) {
        bancoDeDados.putIfAbsent(c, new HashSet<>()); // Não apaga os servidores se já existir. RA: 25057244-2
    }

    // Adiciona um servidor ao conjunto do cliente (Set ignora duplicados pelo IP). RA: 25057244-2
    public void provisionarServidor(Cliente c, Servidor s) {
        bancoDeDados.get(c).add(s);
    }

    // Soma o preço/hora dos servidores LIGADOS do cliente, usando Streams (sem for/if). RA: 25057244-2
    public double calcularFaturaAtiva(Cliente c) {
        return bancoDeDados.getOrDefault(c, new HashSet<>()) // Cliente desconhecido vira conjunto vazio (fatura 0). RA: 25057244-2
                .stream()                                    // Abre o fluxo de servidores. RA: 25057244-2
                .filter(Servidor::isStatusLigado)            // Mantém APENAS os ligados. RA: 25057244-2
                .mapToDouble(Servidor::getPrecoPorHora)      // Extrai o preço por hora. RA: 25057244-2
                .sum();                                      // Soma final. RA: 25057244-2
    }
}
