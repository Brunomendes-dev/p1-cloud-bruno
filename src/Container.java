import java.util.Objects; // Utilitário para equals/hashCode. RA: 25057244-2

// Entidade Container: uma aplicação hospedada dentro de um Servidor. RA: 25057244-2
public class Container {

    private String id;            // Identidade lógica do container. RA: 25057244-2
    private String nomeApp;       // Nome da aplicação que roda nele. RA: 25057244-2
    private double ramNecessaria; // RAM (GB) que o container consome. RA: 25057244-2

    // Construtor conforme UML: Container(id, nomeApp, ramNecessaria). RA: 25057244-2
    public Container(String id, String nomeApp, double ramNecessaria) {
        this.id = id;
        this.nomeApp = nomeApp;
        this.ramNecessaria = ramNecessaria;
    }

    // Getter do ID. RA: 25057244-2
    public String getId() {
        return id;
    }

    // Getter da RAM necessária (usado nos cálculos de capacidade). RA: 25057244-2
    public double getRamNecessaria() {
        return ramNecessaria;
    }

    // Getter do nome da aplicação (não consta no UML, mas o atributo precisa ser acessível). RA: 25057244-2
    public String getNomeApp() {
        return nomeApp;
    }

    // Dois Containers são iguais se tiverem o mesmo ID (regra RN01). RA: 25057244-2
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Mesmo objeto: iguais. RA: 25057244-2
        if (obj == null || getClass() != obj.getClass()) return false; // Nulo/outra classe: diferentes. RA: 25057244-2
        Container outro = (Container) obj; // Converte para comparar o ID. RA: 25057244-2
        return Objects.equals(id, outro.id); // Só o ID decide a igualdade. RA: 25057244-2
    }

    // hashCode coerente com equals: usa apenas o ID. RA: 25057244-2
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
