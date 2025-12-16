import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaAmigoMap {
    private List<Mensagem> mensagens;
    private Map<String, Amigo> amigos; // K: email, V: Objeto Amigo

    public SistemaAmigoMap() {
        this.mensagens = new ArrayList<>();
        this.amigos = new HashMap<>(); // Inicializa o HashMap
    }

    public void cadastraAmigo(String nomeAmigo, String emailAmigo) {
        Amigo novoAmigo = new Amigo(nomeAmigo, emailAmigo);
        // No Map, usamos .put(chave, valor)
        // Isso facilita a busca pelo email posteriormente
        amigos.put(emailAmigo, novoAmigo);
    }

    public Amigo pesquisaAmigo(String emailAmigo) {
        // No Map, a busca é direta pelo .get(chave), sem precisar de for loop
        return amigos.get(emailAmigo); // Retorna null se não achar
    }

    public void enviarMensagemParaTodos(String texto, String emailRemetente, boolean ehAnonima) {
        mensagens.add(new MensagemParaTodos(texto, emailRemetente, ehAnonima));
    }

    public void enviarMensagemParaAlguem(String texto, String emailRemetente, String emailDestinatario, boolean ehAnonima) {
        mensagens.add(new MensagemParaAlguem(texto, emailRemetente, emailDestinatario, ehAnonima));
    }

    public List<Mensagem> pesquisaMensagensAnonimas() {
        List<Mensagem> anonimas = new ArrayList<>();
        for (Mensagem m : mensagens) {
            if (m.ehAnonima()) {
                anonimas.add(m);
            }
        }
        return anonimas;
    }

    public List<Mensagem> pesquisaTodasAsMensagens() {
        return this.mensagens;
    }

    public void configuraAmigoSecretoDe(String emailDaPessoa, String emailAmigoSorteado) throws AmigoInexistenteException {
        // Verifica se a chave (email) existe no mapa
        if (!amigos.containsKey(emailDaPessoa)) {
            throw new AmigoInexistenteException("O amigo com email " + emailDaPessoa + " não existe.");
        }

        Amigo amigo = amigos.get(emailDaPessoa);
        amigo.setEmailAmigoSorteado(emailAmigoSorteado);
    }

    public String pesquisaAmigoSecretoDe(String emailDaPessoa) throws AmigoInexistenteException, AmigoNaoSorteadoException {
        if (!amigos.containsKey(emailDaPessoa)) {
            throw new AmigoInexistenteException("O amigo com email " + emailDaPessoa + " não existe.");
        }

        Amigo amigo = amigos.get(emailDaPessoa);
        if (amigo.getEmailAmigoSorteado() == null) {
            throw new AmigoNaoSorteadoException("O amigo secreto de " + emailDaPessoa + " ainda não foi sorteado.");
        }

        return amigo.getEmailAmigoSorteado();
    }
}