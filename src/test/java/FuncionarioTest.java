import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    @Test
    void deveNotificarUmFuncionario() {
        Setor setor = new Setor("TI");
        Funcionario funcionario = new Funcionario("João Silva", "Gerente");
        funcionario.inscreverNoSetor(setor);
        setor.novaAtividade("Atualização do sistema");
        
        assertNotNull(funcionario.getUltimaNotificacao());
        assertTrue(funcionario.getUltimaNotificacao().contains("João Silva"));
        assertTrue(funcionario.getUltimaNotificacao().contains("TI"));
        assertTrue(funcionario.getUltimaNotificacao().contains("Atualização do sistema"));
    }

    @Test
    void deveNotificarMultiplosFuncionarios() {
        Setor setor = new Setor("RH");
        Funcionario funcionario1 = new Funcionario("Maria Santos", "Analista");
        Funcionario funcionario2 = new Funcionario("Pedro Costa", "Coordenador");
        
        funcionario1.inscreverNoSetor(setor);
        funcionario2.inscreverNoSetor(setor);
        
        setor.novoProjeto("Programa de treinamento");
        
        assertNotNull(funcionario1.getUltimaNotificacao());
        assertNotNull(funcionario2.getUltimaNotificacao());
        assertTrue(funcionario1.getUltimaNotificacao().contains("Maria Santos"));
        assertTrue(funcionario2.getUltimaNotificacao().contains("Pedro Costa"));
        assertTrue(funcionario1.getUltimaNotificacao().contains("Programa de treinamento"));
        assertTrue(funcionario2.getUltimaNotificacao().contains("Programa de treinamento"));
    }

    @Test
    void naoDeveNotificarFuncionarioNaoInscrito() {
        Setor setor = new Setor("Financeiro");
        Funcionario funcionario = new Funcionario("Ana Oliveira", "Diretora");
        
        setor.mudancaStatus("Orçamento aprovado");
        
        assertNull(funcionario.getUltimaNotificacao());
    }

    @Test
    void deveNotificarApenasSetorInscrito() {
        Setor setorTI = new Setor("TI");
        Setor setorRH = new Setor("RH");
        Funcionario funcionario1 = new Funcionario("Carlos Lima", "Gerente");
        Funcionario funcionario2 = new Funcionario("Julia Rocha", "Analista");
        
        funcionario1.inscreverNoSetor(setorTI);
        funcionario2.inscreverNoSetor(setorRH);
        
        setorTI.novaAtividade("Manutenção de servidores");
        
        assertNotNull(funcionario1.getUltimaNotificacao());
        assertNull(funcionario2.getUltimaNotificacao());
        assertTrue(funcionario1.getUltimaNotificacao().contains("Manutenção de servidores"));
    }

    @Test
    void deveCancelarInscricaoDeSetor() {
        Setor setor = new Setor("TI");
        Funcionario funcionario = new Funcionario("Roberto Silva", "Técnico");
        
        funcionario.inscreverNoSetor(setor);
        setor.novaAtividade("Primeira atividade");
        assertNotNull(funcionario.getUltimaNotificacao());
        
        funcionario.cancelarInscricao(setor);
        String notificacaoAnterior = funcionario.getUltimaNotificacao();
        
        setor.novaAtividade("Segunda atividade");
        assertEquals(notificacaoAnterior, funcionario.getUltimaNotificacao());
        assertFalse(funcionario.getUltimaNotificacao().contains("Segunda atividade"));
    }

    @Test
    void deveReceberNotificacoesDeMultiplosSetores() {
        Setor setorTI = new Setor("TI");
        Setor setorRH = new Setor("RH");
        Funcionario diretor = new Funcionario("Fernando Alves", "Diretor");
        
        diretor.inscreverNoSetor(setorTI);
        diretor.inscreverNoSetor(setorRH);
        
        setorTI.novaAtividade("Deploy de aplicação");
        assertTrue(diretor.getUltimaNotificacao().contains("Deploy de aplicação"));
        
        setorRH.novoProjeto("Avaliação de desempenho");
        assertTrue(diretor.getUltimaNotificacao().contains("Avaliação de desempenho"));
    }
}