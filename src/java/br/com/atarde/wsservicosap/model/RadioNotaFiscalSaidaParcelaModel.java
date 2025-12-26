package br.com.atarde.wsservicosap.model;

@SuppressWarnings("serial")
public class RadioNotaFiscalSaidaParcelaModel extends ParcelaNotaFiscalSaidaABModel {

    private Long interfaceId;
    private RadioNotaFiscalSaidaModel notaFiscalSaidaModel;

    public Long getInterfaceId() {
        return interfaceId;
    }

    public void setInterfaceId(Long interfaceId) {
        this.interfaceId = interfaceId;
    }

    public RadioNotaFiscalSaidaModel getNotaFiscalSaidaModel() {
        return notaFiscalSaidaModel;
    }

    public void setNotaFiscalSaidaModel(RadioNotaFiscalSaidaModel notaFiscalSaidaModel) {
        this.notaFiscalSaidaModel = notaFiscalSaidaModel;
    }

}
