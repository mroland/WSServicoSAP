package br.com.atarde.wsservicosap.model;

@SuppressWarnings("serial")
public class EasyclassNotaFiscalSaidaParcelaModel extends ParcelaNotaFiscalSaidaABModel {

    private Long interfaceId;
    private EasyclassNotaFiscalSaidaModel notaFiscalSaidaModel;

    public Long getInterfaceId() {
        return interfaceId;
    }

    public void setInterfaceId(Long interfaceId) {
        this.interfaceId = interfaceId;
    }

    public EasyclassNotaFiscalSaidaModel getNotaFiscalSaidaModel() {
        return notaFiscalSaidaModel;
    }

    public void setNotaFiscalSaidaModel(EasyclassNotaFiscalSaidaModel notaFiscalSaidaModel) {
        this.notaFiscalSaidaModel = notaFiscalSaidaModel;
    }

}
