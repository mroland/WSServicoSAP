package br.com.atarde.wsservicosap.model;

@SuppressWarnings("serial")
public class ClassificadosExecucaoNotaFiscalSaidaModel extends NotaFiscalSaidaABModel {
    
    public ClassificadosExecucaoNotaFiscalSaidaModel(){
        
    }

    public ClassificadosExecucaoNotaFiscalSaidaModel(String atributo, Long interfaceId) {

        if ("interfaceId".equals(atributo)) {

            this.setInterfaceId(interfaceId);

        }
        
    }

}
