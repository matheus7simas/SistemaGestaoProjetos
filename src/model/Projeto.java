package model;

public class Projeto {

    private String nome;
    private String descricao;
    private String dataInicio;
    private String dataTerminoPrevista;
    private StatusProjeto status;
    private Usuario gerenteResponsavel;

    public Projeto(String nome,
                   String descricao,
                   String dataInicio,
                   String dataTerminoPrevista,
                   StatusProjeto status,
                   Usuario gerenteResponsavel) {

        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataTerminoPrevista = dataTerminoPrevista;
        this.status = status;
        this.gerenteResponsavel = gerenteResponsavel;
    }

    public String getNome() {
        return nome;
    }

    public StatusProjeto getStatus() {
        return status;
    }

    public Usuario getGerenteResponsavel() {
        return gerenteResponsavel;
    }
}