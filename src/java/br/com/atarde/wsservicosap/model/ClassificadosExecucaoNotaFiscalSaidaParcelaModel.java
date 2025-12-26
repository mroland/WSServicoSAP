package br.com.atarde.wsservicosap.model;

@SuppressWarnings("serial")
public class ClassificadosExecucaoNotaFiscalSaidaParcelaModel extends ParcelaNotaFiscalSaidaABModel {

    private Long interfaceId;
    private ClassificadosExecucaoNotaFiscalSaidaModel notaFiscalSaidaModel;

    public ClassificadosExecucaoNotaFiscalSaidaParcelaModel() {

    }

    public Long getInterfaceId() {
        return interfaceId;
    }

    public void setInterfaceId(Long interfaceId) {
        this.interfaceId = interfaceId;
    }

    public ClassificadosExecucaoNotaFiscalSaidaModel getNotaFiscalSaidaModel() {
        return notaFiscalSaidaModel;
    }

    public void setNotaFiscalSaidaModel(ClassificadosExecucaoNotaFiscalSaidaModel notaFiscalSaidaModel) {
        this.notaFiscalSaidaModel = notaFiscalSaidaModel;
    }

}
