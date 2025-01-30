/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.atarde.wsservicosap.dao2.back;

import br.com.atarde.wsservicosap.model.RegraDistribuicaoModel;
import br.com.topsys.database.TSDataBaseBrokerIf;
import br.com.topsys.database.factory.TSDataBaseBrokerFactory;

/**
 *
 * @author mroland
 */
public class RegraDistribuicaoDAO {

    public RegraDistribuicaoDAO() {
    }

    public RegraDistribuicaoModel obter(RegraDistribuicaoModel model) {

        TSDataBaseBrokerIf broker = TSDataBaseBrokerFactory.getDataBaseBrokerIf(model.getEmpresaModel().getJndi());

        broker.setSQL("SELECT OOCR.\"OcrCode\", OOCR.\"OcrName\" FROM " + model.getEmpresaModel().getDbInstancia() + ".OOCR WHERE OOCR.\"DimCode\" = ? AND OOCR.\"OcrCode\" = ?", model.getDimensaoModel().getId(), model.getId());

        return (RegraDistribuicaoModel) broker.getObjectBean(RegraDistribuicaoModel.class, "id", "descricao");

    }

}
