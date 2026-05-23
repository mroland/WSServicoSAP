package br.com.atarde.wsservicosap.dao;

import br.com.atarde.wsservicosap.model.NotaFiscalSaidaABModel;
import br.com.atarde.wsservicosap.model.PedidoVendaABModel;
import br.com.atarde.wsservicosap.model.PedidoVendaModel;
import br.com.topsys.database.TSDataBaseBrokerIf;
import br.com.topsys.database.factory.TSDataBaseBrokerFactory;
import java.util.List;

public class PedidoVendaDAO {

    public PedidoVendaModel obterIdExterno(PedidoVendaABModel model) {

        TSDataBaseBrokerIf broker = TSDataBaseBrokerFactory.getDataBaseBrokerIf(model.getEmpresaModel().getJndi());

        broker.setSQL("SELECT ORDR.\"DocEntry\" FROM " + model.getEmpresaModel().getDbInstancia() + ".ORDR WHERE ORDR.\"NumAtCard\" = ? AND ORDR.\"U_ATRD_Origem\"  = ? AND NOT EXISTS (SELECT 1 FROM " + model.getEmpresaModel().getDbInstancia() + ".ORDR C, " + model.getEmpresaModel().getDbInstancia() + ".RDR1 L WHERE C.\"DocEntry\" = L.\"DocEntry\" AND L.\"BaseEntry\" = ORDR.\"DocEntry\" AND C.CANCELED = 'Y') AND ORDR.CANCELED ='N' ", model.getIdExterno(), model.getOrigemModel().getId());

        return (PedidoVendaModel) broker.getObjectBean(PedidoVendaModel.class, "id");

    }

    public List<NotaFiscalSaidaABModel> pesquisarTotalmenteAberta(NotaFiscalSaidaABModel model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
