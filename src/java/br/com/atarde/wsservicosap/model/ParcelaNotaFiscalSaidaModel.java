/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.atarde.wsservicosap.model;

import java.util.List;

/**
 *
 * @author mrolandss
 */
public class ParcelaNotaFiscalSaidaModel extends ParcelaNotaFiscalSaidaABModel{

    private NotaFiscalSaidaABModel notaFiscalSaidaModel;
    private ContasReceberModel contasReceberModel;
    private List<ContasReceberModel> contasReceberModelList;

    public ParcelaNotaFiscalSaidaModel() {
    }
    
    public ParcelaNotaFiscalSaidaModel(ContasReceberModel contasReceberModel){
        
        this.contasReceberModel = contasReceberModel;
        
    }

    public ParcelaNotaFiscalSaidaModel(NotaFiscalSaidaABModel notaFiscalSaidaModel) {
        this.notaFiscalSaidaModel = notaFiscalSaidaModel;
    }

    public NotaFiscalSaidaABModel getNotaFiscalSaidaModel() {
        return notaFiscalSaidaModel;
    }

    public void setNotaFiscalSaidaModel(NotaFiscalSaidaABModel notaFiscalSaidaModel) {
        this.notaFiscalSaidaModel = notaFiscalSaidaModel;
    }
    
    public ContasReceberModel getContasReceberModel() {
        return contasReceberModel;
    }

    public void setContasReceberModel(ContasReceberModel contasReceberModel) {
        this.contasReceberModel = contasReceberModel;
    }

    public List<ContasReceberModel> getContasReceberModelList() {
        return contasReceberModelList;
    }

    public void setContasReceberModelList(List<ContasReceberModel> contasReceberModelList) {
        this.contasReceberModelList = contasReceberModelList;
    }
}
