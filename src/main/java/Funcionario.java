import java.util.Observable;
import java.util.Observer;

public class Funcionario implements Observer {

    private String nome;
    private String cargo;
    private String ultimaNotificacao;

    public Funcionario(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void inscreverNoSetor(Setor setor) {
        setor.addObserver(this);
    }

    public void cancelarInscricao(Setor setor) {
        setor.deleteObserver(this);
    }

    @Override
    public void update(Observable observable, Object arg) {
        if (observable instanceof Setor) {
            Setor setor = (Setor) observable;
            this.ultimaNotificacao = String.format("[%s] %s recebeu notificação do setor '%s': %s", 
                    cargo, nome, setor.getNome(), arg);
            System.out.println(this.ultimaNotificacao);
        }
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + nome + '\'' +
                ", cargo='" + cargo + '\'' +
                '}';
    }
}