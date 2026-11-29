import java.util.ArrayList; // Implementação de lista cronológica. RA: 25057244-2
import java.util.List;      // Interface List. RA: 25057244-2
import java.util.Objects;   // Utilitário para equals/hashCode. RA: 25057244-2

// Entidade Servidor: máquina virtual que hospeda containers. RA: 25057244-2
public class Servidor {

    private String ip;              // Identidade lógica do servidor (IP único). RA: 25057244-2
    private double precoPorHora;    // Valor cobrado por hora ligado. RA: 25057244-2
    private double ramTotal;        // Capacidade total de RAM (GB). RA: 25057244-2
    private boolean statusLigado;   // false = desligado (estado inicial). RA: 25057244-2
    // Inicializado na declaração para nunca ser null (evita NullPointerException). RA: 25057244-2
    private List<Container> containers = new ArrayList<>();

    // Construtor conforme UML: o servidor "nasce" desligado. RA: 25057244-2
    public Servidor(String ip, double ramTotal, double precoPorHora) {
        this.ip = ip;
        this.ramTotal = ramTotal;
        this.precoPorHora = precoPorHora;
        this.statusLigado = false; // Começa desligado (exigido pelo roteiro de testes). RA: 25057244-2
    }

    // Liga o servidor. RA: 25057244-2
    public void ligar() {
        this.statusLigado = true;
    }

    // Desliga o servidor. RA: 25057244-2
    public void desligar() {
        this.statusLigado = false;
    }

    // Aloca um container aplicando Fail-Fast: valida ANTES de adicionar na lista. RA: 25057244-2
    public void alocarContainer(Container c) throws CapacidadeExcedidaException {
        // Regra de Status (unchecked): servidor desligado não aceita containers. RA: 25057244-2
        if (!statusLigado) {
            throw new ServidorOfflineException("Erro: Não é possível alocar containers em um servidor desligado.");
        }
        // Regra de Capacidade (checked): RAM em uso + RAM do novo container não pode passar do total. RA: 25057244-2
        if (calcularRamEmUso() + c.getRamNecessaria() > ramTotal) {
            throw new CapacidadeExcedidaException("Falha Crítica: Memória RAM insuficiente no servidor " + ip + ".");
        }
        containers.add(c); // Passou nas validações: adiciona na lista. RA: 25057244-2
    }

    // Soma a RAM de todos os containers alocados usando Streams (sem for). RA: 25057244-2
    public double calcularRamEmUso() {
        return containers.stream()                       // Abre o fluxo de containers. RA: 25057244-2
                .mapToDouble(Container::getRamNecessaria) // Converte cada container na sua RAM. RA: 25057244-2
                .sum();                                   // Soma tudo. RA: 25057244-2
    }

    // Getter do IP. RA: 25057244-2
    public String getIp() {
        return ip;
    }

    // Getter do preço por hora (usado na fatura). RA: 25057244-2
    public double getPrecoPorHora() {
        return precoPorHora;
    }

    // Getter da RAM total. RA: 25057244-2
    public double getRamTotal() {
        return ramTotal;
    }

    // Getter do status (isStatusLigado: padrão boolean). RA: 25057244-2
    public boolean isStatusLigado() {
        return statusLigado;
    }

    // Getter da lista de containers. RA: 25057244-2
    public List<Container> getContainers() {
        return containers;
    }

    // Dois Servidores são iguais se tiverem o mesmo IP (regra RN01). RA: 25057244-2
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Mesmo objeto: iguais. RA: 25057244-2
        if (obj == null || getClass() != obj.getClass()) return false; // Nulo/outra classe: diferentes. RA: 25057244-2
        Servidor outro = (Servidor) obj; // Converte para comparar o IP. RA: 25057244-2
        return Objects.equals(ip, outro.ip); // Só o IP decide. RA: 25057244-2
    }

    // hashCode coerente com equals: usa apenas o IP. RA: 25057244-2
    @Override
    public int hashCode() {
        return Objects.hash(ip);
    }
}
