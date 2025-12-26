package br.com.atarde.wsservicosap.dao;

import br.com.atarde.wsservicosap.model.ProjetoModel;
import br.com.topsys.database.TSDataBaseBrokerIf;
import br.com.topsys.database.factory.TSDataBaseBrokerFactory;

public class ProjetoDAO {

    public ProjetoModel obter(ProjetoModel model) {

        TSDataBaseBrokerIf broker = TSDataBaseBrokerFactory.getDataBaseBrokerIf(model.getEmpresaModel().getJndi());

        broker.setSQL("SELECT OPRJ.\"PrjCode\" FROM " + model.getEmpresaModel().getDbInstancia() + ".OPRJ WHERE OPRJ.\"PrjCode\" = ?", model.getId());

        return (ProjetoModel) broker.getObjectBean(ProjetoModel.class, "id");
    }

}
