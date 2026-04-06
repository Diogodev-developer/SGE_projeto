package model;

/**
 * Representa o endereço de uma Pessoa (Associação entre classes).
 */
public class Endereco {

    private String logradouro;
    private String numero;
    private String bairro;
    private String cidade;
    private String uf;
    private String cep;

    public Endereco(String logradouro, String numero, String bairro,
                    String cidade, String uf, String cep) {
        setLogradouro(logradouro);
        setNumero(numero);
        setBairro(bairro);
        setCidade(cidade);
        setUf(uf);
        setCep(cep);
    }

    // ── Getters e Setters ────────────────────────────────────────────────────

    public String getLogradouro() { return logradouro; }
    public void setLogradouro(String logradouro) {
        if (logradouro == null || logradouro.trim().isEmpty())
            throw new IllegalArgumentException("Logradouro não pode ser vazio.");
        this.logradouro = logradouro.trim();
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = (numero == null || numero.trim().isEmpty()) ? "S/N" : numero.trim(); }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) {
        if (bairro == null || bairro.trim().isEmpty())
            throw new IllegalArgumentException("Bairro não pode ser vazio.");
        this.bairro = bairro.trim();
    }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) {
        if (cidade == null || cidade.trim().isEmpty())
            throw new IllegalArgumentException("Cidade não pode ser vazia.");
        this.cidade = cidade.trim();
    }

    public String getUf() { return uf; }
    public void setUf(String uf) {
        if (uf == null || uf.trim().length() != 2)
            throw new IllegalArgumentException("UF deve ter exatamente 2 caracteres.");
        this.uf = uf.trim().toUpperCase();
    }

    public String getCep() { return cep; }
    public void setCep(String cep) {
        if (cep == null || !cep.matches("\\d{5}-\\d{3}"))
            throw new IllegalArgumentException("CEP inválido. Use o formato: 00000-000");
        this.cep = cep;
    }

    @Override
    public String toString() {
        return String.format("%s, %s - %s, %s/%s - CEP: %s",
                logradouro, numero, bairro, cidade, uf, cep);
    }
}
