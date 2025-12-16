import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

public class SistemaAmigoMapTest {

    SistemaAmigoMap sistema;

    @BeforeEach
    public void setUp() {
        sistema = new SistemaAmigoMap();
    }

    @Test
    public void testPesquisaAmigo() {
        sistema.cadastraAmigo("João", "joao@teste.com");
        Amigo a = sistema.pesquisaAmigo("joao@teste.com");
        assertNotNull(a);
        assertEquals("João", a.getNome());
        assertNull(sistema.pesquisaAmigo("inexistente@teste.com"));
    }

    @Test
    public void testConfiguraAmigoSecreto() {
        sistema.cadastraAmigo("Ana", "ana@teste.com");
        try {
            sistema.configuraAmigoSecretoDe("ana@teste.com", "pedro@teste.com");
            // Se chegou aqui, funcionou. Verificamos se foi setado corretamente.
            assertEquals("pedro@teste.com", sistema.pesquisaAmigo("ana@teste.com").getEmailAmigoSorteado());
        } catch (AmigoInexistenteException e) {
            fail("Não deveria lançar exceção aqui");
        }
    }

    @Test
    public void testConfiguraAmigoInexistente() {
        assertThrows(AmigoInexistenteException.class, () -> {
            sistema.configuraAmigoSecretoDe("fantasma@teste.com", "alguem@teste.com");
        });
    }

    @Test
    public void testPesquisaAmigoSecretoNaoSorteado() {
        sistema.cadastraAmigo("Carlos", "carlos@teste.com");
        assertThrows(AmigoNaoSorteadoException.class, () -> {
            sistema.pesquisaAmigoSecretoDe("carlos@teste.com");
        });
    }
}