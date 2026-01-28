package br.com.fabioalvaro.bffs.exceptions;

/**
 * Exceção padrão para erros de regra de negócio.
 */
public class BusinessException extends RuntimeException {
    private final Integer statusCode;
    private final String campo;
    private final String detalhe;

    public BusinessException(Integer statusCode, String campo, String detalhe) {
        super(String.format("%s:%s", campo, detalhe));
        this.statusCode = statusCode;
        this.campo = campo;
        this.detalhe = detalhe;
    }

    public Integer getStatusCode() { return statusCode; }
    public String getDetalhe() { return detalhe; }
    public String getCampo() { return campo; }
}