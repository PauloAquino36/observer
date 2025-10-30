import java.util.Observable;

public class Setor extends Observable {

    private String nome;
    private String ultimaAtualizacao;

    public Setor(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String getUltimaAtualizacao() {
        return ultimaAtualizacao;
    }

    public void novaAtividade(String atividade) {
        this.ultimaAtualizacao = atividade;
        setChanged();
        notifyObservers(atividade);
    }

    public void novoProjeto(String projeto) {
        this.ultimaAtualizacao = "Novo projeto: " + projeto;
        setChanged();
        notifyObservers(this.ultimaAtualizacao);
    }

    public void mudancaStatus(String status) {
        this.ultimaAtualizacao = "Status alterado: " + status;
        setChanged();
        notifyObservers(this.ultimaAtualizacao);
    }

    @Override
    public String toString() {
        return "Setor{" +
                "nome='" + nome + '\'' +
                ", ultimaAtualizacao='" + ultimaAtualizacao + '\'' +
                '}';
    }
}