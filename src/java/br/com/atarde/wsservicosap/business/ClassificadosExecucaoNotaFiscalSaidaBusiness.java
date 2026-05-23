package br.com.atarde.wsservicosap.business;

import br.com.atarde.wsservicosap.dao.ClassificadosExecucaoNotaFiscalSaidaDAO;
import br.com.atarde.wsservicosap.dao.ClassificadosExecucaoPedidoVendaDAO;
import br.com.atarde.wsservicosap.dao.EstoqueDAO;
import br.com.atarde.wsservicosap.dao.ProjetoDAO;
import br.com.atarde.wsservicosap.dao.UtilizacaoDAO;
import br.com.atarde.wsservicosap.dao2.back.RegraDistribuicaoDAO;
import br.com.atarde.wsservicosap.model.ClassificadosExecucaoNotaFiscalSaidaLinhaModel;
import br.com.atarde.wsservicosap.model.ClassificadosExecucaoNotaFiscalSaidaModel;
import br.com.atarde.wsservicosap.model.ClassificadosExecucaoPedidoVendaModel;
import br.com.atarde.wsservicosap.model.CodigoImpostoModel;
import br.com.atarde.wsservicosap.model.EstoqueModel;
import br.com.atarde.wsservicosap.model.NotaFiscalSaidaLinhaABModel;
import br.com.atarde.wsservicosap.model.ProjetoModel;
import br.com.atarde.wsservicosap.model.RegraDistribuicaoModel;
import br.com.atarde.wsservicosap.model.StatusModel;
import br.com.atarde.wsservicosap.model.UtilizacaoModel;
import br.com.atarde.wsservicosap.util.Constantes;
import br.com.atarde.wsservicosap.util.Utilitarios;
import br.com.topsys.exception.TSApplicationException;
import br.com.topsys.util.TSUtil;
import java.util.List;

public class ClassificadosExecucaoNotaFiscalSaidaBusiness extends NotaFiscalSaidaBusiness {

    private StringBuilder info;

    private ClassificadosExecucaoNotaFiscalSaidaModel nota;

    public ClassificadosExecucaoNotaFiscalSaidaBusiness() {
    }

    public ClassificadosExecucaoNotaFiscalSaidaBusiness(ClassificadosExecucaoNotaFiscalSaidaModel model) {

        super(model);

    }

    @Override
    public String validar() {

        StringBuilder retorno = new StringBuilder();

        ClassificadosExecucaoNotaFiscalSaidaLinhaModel linha;

        this.nota = (ClassificadosExecucaoNotaFiscalSaidaModel) super.getDocumento();

        if (TSUtil.isEmpty(this.nota)) {

            return Constantes.NOTAFISCAL;

        } else {

            retorno.append(this.validarGlobal(this.nota));

            if ("".equals(retorno.toString())) {

                if (!TSUtil.isEmpty(new ClassificadosExecucaoNotaFiscalSaidaDAO().obterIdExternoInterface(nota)) || this.isExistePedidoVendaInterface(nota)) {

                    retorno.append(Constantes.NOTAFISCALEXPORTADA + "\n");

                    return retorno.toString();

                }

                // this.nota.setFilialModel(new FilialModel());
                if (this.nota.getOrigemModel().getId() != 8 && this.nota.getOrigemModel().getId() != 14) {

                    retorno.append(Constantes.OBJETO_ORIGEM_CLASSIFICADOS + "\n");

                } else {

                    if (this.nota.getOrigemModel().getId().equals(14L) && !TSUtil.isEmpty(this.nota.getFilialModel()) && !TSUtil.isEmpty(this.nota.getFilialModel().getId()) && !this.nota.getFilialModel().getId().equals(3)) { //ATN

                        retorno.append(Constantes.OBJETO_OBRIGATORIO_NOTAFISCAL_FILIAL_ATN + "\n");

                    }

                    if (this.nota.getOrigemModel().getId().equals(8L) && !TSUtil.isEmpty(this.nota.getFilialModel()) && !TSUtil.isEmpty(this.nota.getFilialModel().getId()) && !this.nota.getFilialModel().getId().equals(1)) { //JORNAL

                        retorno.append(Constantes.OBJETO_OBRIGATORIO_NOTAFISCAL_FILIAL_JORNAL + "\n");

                    }

                }

            }

            if (!TSUtil.isEmpty(this.nota.getNotaFiscalSaidaLinhaModelList()) && TSUtil.isEmpty(retorno.toString())) {

                for (NotaFiscalSaidaLinhaABModel item : this.nota.getNotaFiscalSaidaLinhaModelList()) {

                    linha = (ClassificadosExecucaoNotaFiscalSaidaLinhaModel) item;

                    // linha.getCodigoImpostoModel().setId("5933-001"); colocavam fixo
                    //linha.getCodigoImpostoModel().setId("5102-001"); //teste apenas
                    linha.setCodigoImpostoModel(new CodigoImpostoModel());

                    linha.setUtilizacaoModel(new UtilizacaoModel());

                    //linha.getUtilizacaoModel().setId(19L); colocavam fixo
                    linha.getUtilizacaoModel().setId(9L); //teste apenas

                    linha.setEstoqueModel(new EstoqueModel());

                    if (this.nota.getFilialModel().getId().equals(3)) { //ATN

                        linha.getEstoqueModel().setId("399");

                    } else {

                        linha.getEstoqueModel().setId("199");

                    }

                    if ((!TSUtil.isEmpty(Utilitarios.tratarString(linha.getEstoqueModel().getId())) && TSUtil.isEmpty(new EstoqueDAO().obter(new EstoqueModel(linha.getEstoqueModel().getId(), linha.getEmpresaModel()))))) {

                        retorno.append(Constantes.OBJETO_OBRIGATORIO_NOTAFISCALSAIDA_LINHA_ITEM_ESTOQUE + Constantes.CAMPO_OBRIGATORIO + "\n");

                    }

                    if ((!TSUtil.isEmpty(Utilitarios.tratarLong(linha.getUtilizacaoModel().getId())) && TSUtil.isEmpty(new UtilizacaoDAO().obter(new UtilizacaoModel(linha.getUtilizacaoModel().getId(), linha.getEmpresaModel()))))) {

                        retorno.append(Constantes.OBJETO_OBRIGATORIO_LINHA_UTILIZACAO + Constantes.CAMPO_OBRIGATORIO + "\n");

                    }

                    if (TSUtil.isEmpty(linha.getUnidadeNegocioModel()) || TSUtil.isEmpty(linha.getUnidadeNegocioModel().getId()) || TSUtil.isEmpty(linha.getUnidadeNegocioModel().getDimensaoModel()) || TSUtil.isEmpty(linha.getUnidadeNegocioModel().getDimensaoModel().getId()) || (!TSUtil.isEmpty(Utilitarios.tratarString(linha.getUnidadeNegocioModel().getId())) && TSUtil.isEmpty(new RegraDistribuicaoDAO().obter(new RegraDistribuicaoModel(linha.getUnidadeNegocioModel().getId(), linha.getEmpresaModel(), linha.getUnidadeNegocioModel().getDimensaoModel()))))) {

                        retorno.append(Constantes.OBJETO_OBRIGATORIO_REGRA_DISTRIBUICAO_UNIDADE_NEGOCIO + Constantes.CAMPO_OBRIGATORIO + "\n");

                    }

                    if ((!TSUtil.isEmpty(linha.getProjetoModel()) && !TSUtil.isEmpty(Utilitarios.tratarString(linha.getProjetoModel().getId())) && TSUtil.isEmpty(new ProjetoDAO().obter(new ProjetoModel(linha.getProjetoModel().getId(), linha.getEmpresaModel()))))) {

                        retorno.append(Constantes.OBJETO_OBRIGATORIO_LINHA_PROJETO + Constantes.CAMPO_OBRIGATORIO + "\n");

                    }

                }

            }

            return retorno.toString();

        }

    }

    @Override
    public String inserir() throws TSApplicationException {

        String retorno;

        this.nota.setStatusModel(new StatusModel(0L));

        if (this.nota.isFlagNotaFiscalSaida()) {

            new ClassificadosExecucaoNotaFiscalSaidaDAO().inserirInterface(this.nota);

        } else if (this.nota.isFlagPedidoVenda()) {

            new ClassificadosExecucaoPedidoVendaDAO().inserirInterface(this.nota);

        }

        retorno = null;

        return retorno;

    }

    public List<ClassificadosExecucaoNotaFiscalSaidaModel> pesquisar(ClassificadosExecucaoNotaFiscalSaidaModel model) throws TSApplicationException {

        this.info = new StringBuilder();

        if (this.validarPesquisar(model)) {

            return new ClassificadosExecucaoNotaFiscalSaidaDAO().pesquisar(model);

        } else {

            throw new TSApplicationException(this.info.toString());

        }

    }

    private Boolean validarPesquisar(ClassificadosExecucaoNotaFiscalSaidaModel model) {

        Boolean retorno = true;

        if (TSUtil.isEmpty(model)) {

            this.info.append(Constantes.CLASSIFICADOSEXECUCAONOTAFISCALSAIDAMODEL + Constantes.CAMPO_OBRIGATORIO + "\n");

            retorno = false;

        } else {

            if (TSUtil.isEmpty(model.getOrigemModel())) {

                if (!TSUtil.isEmpty(model.getOrigemModel().getId())) {

                    if (model.getOrigemModel().getId() != 8) {

                        this.info.append(Constantes.OBJETO_ORIGEM_CLASSIFICADOS + Constantes.CAMPO_OBRIGATORIO + "\n");

                        retorno = false;

                    }

                }

            }
        }

        return retorno;

    }

    private boolean isExistePedidoVendaInterface(ClassificadosExecucaoNotaFiscalSaidaModel model) {

        boolean retorno = false;

        ClassificadosExecucaoPedidoVendaModel saida = new ClassificadosExecucaoPedidoVendaModel(model.getEmpresaModel());
        saida.setOrigemModel(model.getOrigemModel());
        saida.setIdExterno(model.getIdExterno());

        if (!TSUtil.isEmpty(new ClassificadosExecucaoPedidoVendaDAO().obterIdExternoInterface(saida))) {

            retorno = true;

        }

        return retorno;

    }

}
