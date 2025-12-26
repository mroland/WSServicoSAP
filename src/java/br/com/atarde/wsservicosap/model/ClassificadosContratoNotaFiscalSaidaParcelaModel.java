package br.com.atarde.wsservicosap.model;

@SuppressWarnings("serial")
public class ClassificadosContratoNotaFiscalSaidaParcelaModel extends ParcelaNotaFiscalSaidaABModel {
    
    private Long interfaceId;
    private ClassificadosContratoNotaFiscalSaidaModel notaFiscalSaidaModel;

    public Long getInterfaceId() {
        return interfaceId;
    }

    public void setInterfaceId(Long interfaceId) {
        this.interfaceId = interfaceId;
    }

    public ClassificadosContratoNotaFiscalSaidaModel getNotaFiscalSaidaModel() {
        return notaFiscalSaidaModel;
    }

    public void setNotaFiscalSaidaModel(ClassificadosContratoNotaFiscalSaidaModel notaFiscalSaidaModel) {
        this.notaFiscalSaidaModel = notaFiscalSaidaModel;
    }
    
    

}
