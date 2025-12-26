/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.atarde.wsservicosap.model;

import java.io.Serializable;

/**
 *
 * @author marcu
 */
@SuppressWarnings("serial")
public class ProjetoModel implements Serializable {

    //Tabela OPRJ
    private String id;
    private String descricao;
    private EmpresaModel empresaModel;

    public ProjetoModel() {

    }

    public ProjetoModel(String id, EmpresaModel empresaModel) {
        this.id = id;
        this.empresaModel = empresaModel;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public EmpresaModel getEmpresaModel() {
        return empresaModel;
    }

    public void setEmpresaModel(EmpresaModel empresaModel) {
        this.empresaModel = empresaModel;
    }

}
