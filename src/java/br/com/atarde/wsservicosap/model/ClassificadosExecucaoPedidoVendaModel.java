package br.com.atarde.wsservicosap.model;

@SuppressWarnings("serial")
public class ClassificadosExecucaoPedidoVendaModel extends PedidoVendaABModel {
    
    public ClassificadosExecucaoPedidoVendaModel(){
        
    }

    public ClassificadosExecucaoPedidoVendaModel(String atributo, Long interfaceId) {

        if ("interfaceId".equals(atributo)) {

            this.setInterfaceId(interfaceId);

        }
        
    }

    public ClassificadosExecucaoPedidoVendaModel(EmpresaModel empresaModel) {

        this.setEmpresaModel(empresaModel);
        
    }

}
