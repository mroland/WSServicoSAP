package br.com.atarde.wsservicosap.dao;

import br.com.atarde.wsservicosap.model.ClassificadosExecucaoNotaFiscalSaidaLinhaModel;
import br.com.atarde.wsservicosap.model.ClassificadosExecucaoNotaFiscalSaidaModel;
import br.com.atarde.wsservicosap.model.ClassificadosExecucaoNotaFiscalSaidaParcelaModel;
import br.com.atarde.wsservicosap.model.ClassificadosExecucaoPedidoVendaModel;
import br.com.atarde.wsservicosap.model.NotaFiscalSaidaLinhaABModel;
import br.com.atarde.wsservicosap.model.ParcelaNotaFiscalSaidaABModel;
import br.com.topsys.database.TSDataBaseBrokerIf;
import br.com.topsys.database.factory.TSDataBaseBrokerFactory;
import br.com.topsys.exception.TSApplicationException;
import br.com.topsys.util.TSUtil;
import java.sql.Timestamp;
import java.util.List;

public class ClassificadosExecucaoPedidoVendaDAO {

    public void inserirInterface(ClassificadosExecucaoNotaFiscalSaidaModel model) throws TSApplicationException {

        TSDataBaseBrokerIf broker = TSDataBaseBrokerFactory.getDataBaseBrokerIf();

        broker.beginTransaction();

        model.setInterfaceId(broker.getSequenceNextValue("classificados_execucao_pedidovenda_id_seq"));

        broker.setSQL("INSERT INTO CLASSIFICADOS_EXECUCAO_PEDIDOVENDA (ID, CLIENTE_COBRANCA_ID, CLIENTE_COBRANCA_TIPO_IDENTIFICADOR,CLIENTE_COBRANCA_IDENTIFICADOR,CLIENTE_COBRANCA_NOME,CLIENTE_COBRANCA_NOME_FANTASIA,CLIENTE_COBRANCA_TELEFONE_RESIDENCIAL,CLIENTE_COBRANCA_TELEFONE_CELULAR,CLIENTE_COBRANCA_FAX,CLIENTE_COBRANCA_EMAIL,CLIENTE_COBRANCA_OBSERVACAO,CLIENTE_COBRANCA_ENDERECO_LOGRADOURO,CLIENTE_COBRANCA_ENDERECO_NUMERO,CLIENTE_COBRANCA_ENDERECO_COMPLEMENTO,CLIENTE_COBRANCA_ENDERECO_BAIRRO,CLIENTE_COBRANCA_ENDERECO_CIDADE,CLIENTE_COBRANCA_ENDERECO_ESTADO,CLIENTE_COBRANCA_ENDERECO_CEP,CLIENTE_COBRANCA_ENDERECO_PAIS, CLIENTE_COBRANCA_ENDERECO_MUNICIPIO,CLIENTE_COBRANCA_INSCRICAO_ESTADUAL,CLIENTE_COBRANCA_INSCRICAO_ESTADUAL_SUBTRIB,CLIENTE_COBRANCA_INSCRICAO_MUNICIPAL,CLIENTE_COBRANCA_INSCRICAO_INSS,CLIENTE_COBRANCA_DATA_ATUALIZACAO,CLIENTE_COBRANCA_CLASSIFICACAO_ID,VENDEDOR_TIPO_IDENTIFICADOR,VENDEDOR_IDENTIFICADOR,VENDEDOR_NOME,VENDEDOR_DATA_ATUALIZACAO,VENDEDOR_GRUPO_COMISSAO_ID,ID_EXTERNO,ORIGEM_ID,DATA_LANCAMENTO,DATA_DOCUMENTO,DATA_VENCIMENTO,CONDICAO_PAGAMENTO,U_VALOR_BRUTO,VALOR,DATA_CRIACAO,DATA_ATUALIZACAO,CRIADO_POR,ATUALIZADO_POR,DATA_EXPORTACAO, U_ENDERECO_ENTREGA,SEQUENCIA, STATUS_ID, U_VENDEDOR_CGA, EMPRESA_ID, CLIENTE_COBRANCA_ENDERECO_ENTREGA_DEFAULT, CLIENTE_COBRANCA_ENDERECO_COBRANCA_DEFAULT, CLIENTE_COBRANCA_FLAG_ENDERECO, FILIAL_ID) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",
                model.getInterfaceId(),
                model.getClienteCobrancaModel().getId(),
                model.getClienteCobrancaModel().getIdentificadorFiscalModel().getTipoIdentificador(),
                model.getClienteCobrancaModel().getIdentificadorFiscalModel().getIdentificador(),
                model.getClienteCobrancaModel().getNome(),
                model.getClienteCobrancaModel().getNomeFantasia(),
                model.getClienteCobrancaModel().getTelefoneResidencial(),
                model.getClienteCobrancaModel().getTelefoneCelular(),
                model.getClienteCobrancaModel().getFax(),
                model.getClienteCobrancaModel().getEmail(),
                model.getClienteCobrancaModel().getObservacao(),
                model.getClienteCobrancaModel().getEnderecoModel().getLogradouro(),
                model.getClienteCobrancaModel().getEnderecoModel().getNumero(),
                model.getClienteCobrancaModel().getEnderecoModel().getComplemento(),
                model.getClienteCobrancaModel().getEnderecoModel().getBairro(),
                model.getClienteCobrancaModel().getEnderecoModel().getCidade(),
                model.getClienteCobrancaModel().getEnderecoModel().getEstado(),
                model.getClienteCobrancaModel().getEnderecoModel().getCep(),
                model.getClienteCobrancaModel().getEnderecoModel().getPais(),
                model.getClienteCobrancaModel().getEnderecoModel().getMunicipioModel().getId(),
                model.getClienteCobrancaModel().getIdentificadorFiscalModel().getInscricaoEstadual(),
                model.getClienteCobrancaModel().getIdentificadorFiscalModel().getInscricaoEstadualSubstitutoTributaria(),
                model.getClienteCobrancaModel().getIdentificadorFiscalModel().getInscricaoMunicipal(),
                model.getClienteCobrancaModel().getIdentificadorFiscalModel().getInscricaoINSS(),
                model.getClienteCobrancaModel().getDataAtualizacao(),
                model.getClienteCobrancaModel().getClassificacaoModel().getId(),
                model.getVendedorModel().getIdentificadorFiscalModel().getTipoIdentificador(),
                model.getVendedorModel().getIdentificadorFiscalModel().getIdentificador(),
                model.getVendedorModel().getNome(),
                model.getVendedorModel().getDataAtualizacao(),
                model.getVendedorModel().getGrupoComissaoModel().getId(),
                model.getIdExterno(),
                model.getOrigemModel().getId(),
                model.getDataLancamento(),
                model.getDataDocumento(),
                model.getDataVencimento(),
                model.getCondicaoPagamentoModel().getId(),
                model.getuValorBruto(),
                model.getValorLiquido(),
                new Timestamp(model.getDataCriacao().getTime()),
                new Timestamp(model.getDataAtualizacao().getTime()),
                model.getCriadoPor(),
                model.getAtualizadoPor(),
                new Timestamp(System.currentTimeMillis()),
                model.getuEnderecoEntrega(),
                model.getSequenciaModel().getId(),
                model.getStatusModel().getId(),
                model.getVendedorModel().getUCga(),
                model.getEmpresaModel().getId(),
                model.getClienteCobrancaModel().getEnderecoEntregaDefault(),
                model.getClienteCobrancaModel().getEnderecoCobrancaDefault(),
                model.getClienteCobrancaModel().getFlagEndereco(),
                model.getFilialModel().getId());

        broker.execute();

        for (NotaFiscalSaidaLinhaABModel item : model.getNotaFiscalSaidaLinhaModelList()) {

            ClassificadosExecucaoNotaFiscalSaidaLinhaModel classificadosExecucaoNotaFiscalSaidaLinhaModel = (ClassificadosExecucaoNotaFiscalSaidaLinhaModel) item;

            classificadosExecucaoNotaFiscalSaidaLinhaModel.setNotaFiscalSaidaModel(model);

            this.inserirInterface(classificadosExecucaoNotaFiscalSaidaLinhaModel, broker);

        }

        if (!TSUtil.isEmpty(model.getParcelas())) {

            for (ParcelaNotaFiscalSaidaABModel item : model.getParcelas()) {

                ClassificadosExecucaoNotaFiscalSaidaParcelaModel linha = (ClassificadosExecucaoNotaFiscalSaidaParcelaModel) item;

                linha.setNotaFiscalSaidaModel(new ClassificadosExecucaoNotaFiscalSaidaModel("interfaceId", model.getInterfaceId()));

                this.inserirInterface(linha, broker);

            }

        }

        broker.endTransaction();

    }

    private void inserirInterface(ClassificadosExecucaoNotaFiscalSaidaLinhaModel model, TSDataBaseBrokerIf broker) throws TSApplicationException {

        model.setInterfaceId(broker.getSequenceNextValue("classificados_execucao_pedidovenda_linha_id_seq"));

        broker.setSQL("INSERT INTO CLASSIFICADOS_EXECUCAO_PEDIDOVENDA_LINHA (ID, ITEM,QUANTIDADE,VALOR,CODIGO_IMPOSTO,CLASSIFICADOS_EXECUCAO_PEDIDOVENDA_ID, UTILIZACAO_ID, DEPOSITO_ID, UNIDADE_NEGOCIO_ID, PROJETO_ID) VALUES (?,?,?,?,?,?,?,?,?,?)",
                model.getInterfaceId(),
                model.getItemModel().getId(),
                model.getQuantidade(),
                model.getValor(),
                model.getCodigoImpostoModel().getId(),
                model.getNotaFiscalSaidaModel().getInterfaceId(),
                model.getUtilizacaoModel().getId(),
                model.getEstoqueModel().getId(),
                model.getUnidadeNegocioModel().getId(),
                TSUtil.isEmpty(model.getProjetoModel()) ? null : model.getProjetoModel().getId());

        broker.execute();

    }

    public ClassificadosExecucaoPedidoVendaModel obterIdExternoInterface(ClassificadosExecucaoPedidoVendaModel model) {

        TSDataBaseBrokerIf broker = TSDataBaseBrokerFactory.getDataBaseBrokerIf();

        broker.setSQL("SELECT ID FROM CLASSIFICADOS_EXECUCAO_PEDIDOVENDA WHERE ID_EXTERNO = ? AND EMPRESA_ID = ?", model.getIdExterno(), model.getEmpresaModel().getId());

        return (ClassificadosExecucaoPedidoVendaModel) broker.getObjectBean(ClassificadosExecucaoPedidoVendaModel.class, "interfaceId");
    }

    @SuppressWarnings("unchecked")
    public List<ClassificadosExecucaoNotaFiscalSaidaModel> pesquisar(ClassificadosExecucaoNotaFiscalSaidaModel model) {

        TSDataBaseBrokerIf broker = TSDataBaseBrokerFactory.getDataBaseBrokerIf();

        broker.setPropertySQL("easyclassnotafiscalsaidadao.pesquisar", model.getIdExterno(), model.getOrigemModel().getId());

        return broker.getCollectionBean(ClassificadosExecucaoNotaFiscalSaidaModel.class, "id", "idExterno", "origemModel.id", "statusModel.id", "statusModel.descricao", "mensagemErroImportacao", "dataExportacao", "dataImportacao");

    }

    private ClassificadosExecucaoNotaFiscalSaidaParcelaModel inserirInterface(ClassificadosExecucaoNotaFiscalSaidaParcelaModel model, TSDataBaseBrokerIf broker) throws TSApplicationException {

        model.setInterfaceId(broker.getSequenceNextValue("classificados_execucao_pedidovenda_parcelas_id_seq"));

        broker.setSQL("INSERT INTO CLASSIFICADOS_EXECUCAO_PEDIDOVENDA_PARCELAS(ID, PEDIDOVENDA_ID, DATA_VENCIMENTO, VALOR) VALUES(?,?,?,?)",
                model.getInterfaceId(),
                model.getNotaFiscalSaidaModel().getInterfaceId(),
                model.getDataVencimento(),
                model.getValor());

        broker.execute();

        return model;

    }
}
