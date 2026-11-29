import java.util.Objects; // Importa utilitário para equals/hashCode null-safe. RA: 25057244-2

// Entidade Cliente: dona dos servidores no banco de dados do CloudManager. RA: 25057244-2
public class Cliente {

    private String cpf;  // Identidade lógica do cliente (CPF único). RA: 25057244-2
    private String nome; // Nome/razão social do cliente. RA: 25057244-2

    // Construtor conforme UML: Cliente(cpf, nome). RA: 25057244-2
    public Cliente(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    // Getter do CPF (atributo privado, acesso só por método). RA: 25057244-2
    public String getCpf() {
        return cpf;
    }

    // Getter do nome. RA: 25057244-2
    public String getNome() {
        return nome;
    }

    // Dois Clientes são iguais se tiverem o mesmo CPF (regra RN01). RA: 25057244-2
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Mesmo objeto na memória: iguais. RA: 25057244-2
        if (obj == null || getClass() != obj.getClass()) return false; // Nulo ou de outra classe: diferentes. RA: 25057244-2
        Cliente outro = (Cliente) obj; // Converte para Cliente para comparar o CPF. RA: 25057244-2
        return Objects.equals(cpf, outro.cpf); // Compara somente o CPF. RA: 25057244-2
    }

    // hashCode coerente com equals: usa apenas o CPF. RA: 25057244-2
    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }
}
