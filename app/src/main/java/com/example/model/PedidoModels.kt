package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class GrupoFormulario {
    MOBILIDADE_LEITO,
    PROTESE_PERNA,
    FRALDAS_GERIATRICAS,
    MEDICACOES
}

enum class CategoriaAjuda(
    val titulo: String,
    val tituloCurto: String,
    val subtitulo: String,
    val requisitosResumo: String,
    val grupo: GrupoFormulario
) {
    CADEIRA_RODAS(
        titulo = "Cadeira de Rodas",
        tituloCurto = "Cadeira Rodas",
        subtitulo = "Locomoção segura e dignidade no dia a dia",
        requisitosResumo = "Nome, endereço, telefone, peso e foto do RG (frente)",
        grupo = GrupoFormulario.MOBILIDADE_LEITO
    ),
    CADEIRA_HIGIENICA(
        titulo = "Cadeira Higiênica",
        tituloCurto = "Higiênica",
        subtitulo = "Apoio para banho e higiene com segurança",
        requisitosResumo = "Nome, endereço, telefone, peso e foto do RG (frente)",
        grupo = GrupoFormulario.MOBILIDADE_LEITO
    ),
    MULETAS(
        titulo = "Muletas",
        tituloCurto = "Muletas",
        subtitulo = "Apoio canadense ou axilar para reabilitação",
        requisitosResumo = "Nome, endereço, telefone, peso e foto do RG (frente)",
        grupo = GrupoFormulario.MOBILIDADE_LEITO
    ),
    ANDADOR(
        titulo = "Andadores",
        tituloCurto = "Andadores",
        subtitulo = "Estabilidade e autonomia para caminhar",
        requisitosResumo = "Nome, endereço, telefone, peso e foto do RG (frente)",
        grupo = GrupoFormulario.MOBILIDADE_LEITO
    ),
    CAMA_HOSPITALAR(
        titulo = "Cama Hospitalar",
        tituloCurto = "Cama Hosp.",
        subtitulo = "Conforto e cuidado domiciliar adequado",
        requisitosResumo = "Nome, endereço, telefone, peso e foto do RG (frente)",
        grupo = GrupoFormulario.MOBILIDADE_LEITO
    ),
    PROTESE_PERNA(
        titulo = "Prótese de Perna Sob Medida",
        tituloCurto = "Prótese Perna",
        subtitulo = "Avaliação personalizada para voltar a caminhar",
        requisitosResumo = "Nome completo, telefone e tempo de amputação",
        grupo = GrupoFormulario.PROTESE_PERNA
    ),
    FRALDAS_GERIATRICAS(
        titulo = "Fraldas Geriátricas",
        tituloCurto = "Fraldas",
        subtitulo = "Cuidado contínuo nos tamanhos P, M, G, XG e XXG",
        requisitosResumo = "Nome completo, endereço, telefone e tamanho da fralda",
        grupo = GrupoFormulario.FRALDAS_GERIATRICAS
    ),
    MEDICACOES(
        titulo = "Medicações",
        tituloCurto = "Medicações",
        subtitulo = "Acesso solidário a tratamentos prescritos",
        requisitosResumo = "Nome completo, endereço e foto da receita atualizada",
        grupo = GrupoFormulario.MEDICACOES
    );

    companion object {
        fun fromRaw(raw: String?): CategoriaAjuda =
            entries.firstOrNull { it.name == raw } ?: CADEIRA_RODAS
    }
}

enum class StatusPedido(
    val label: String,
    val descricaoTransparencia: String,
    val etapa: Int,
    val progresso: Float
) {
    EM_ANALISE(
        label = "Em análise",
        descricaoTransparencia = "Recebemos sua solicitação. Nossa equipe social está avaliando os dados e documentos.",
        etapa = 1,
        progresso = 0.35f
    ),
    APROVADO(
        label = "Aprovado",
        descricaoTransparencia = "Solicitação aprovada na triagem! Estamos organizando a entrega ou retirada.",
        etapa = 2,
        progresso = 0.72f
    ),
    ENTREGUE(
        label = "Entregue",
        descricaoTransparencia = "Auxílio entregue ao beneficiário com sucesso.",
        etapa = 3,
        progresso = 1.0f
    ),
    CANCELADO(
        label = "Cancelado",
        descricaoTransparencia = "Solicitação encerrada/cancelada.",
        etapa = 0,
        progresso = 0f
    );

    companion object {
        fun fromRaw(raw: String?): StatusPedido =
            entries.firstOrNull { it.name == raw } ?: EM_ANALISE
    }
}

data class ResumoStatusPedidos(
    val emAnalise: Int = 0,
    val aprovados: Int = 0,
    val entregues: Int = 0,
    val cancelados: Int = 0
) {
    val totalAtivos: Int get() = emAnalise + aprovados
    val totalGeral: Int get() = emAnalise + aprovados + entregues + cancelados
}

enum class TamanhoFralda(val codigo: String, val descricao: String) {
    P("P", "P • 30 a 40 kg"),
    M("M", "M • 40 a 70 kg"),
    G("G", "G • 70 a 90 kg"),
    XG("XG", "XG • Acima de 90 kg"),
    XXG("XXG", "XXG • Extra Grande");

    companion object {
        fun fromRaw(raw: String?): TamanhoFralda? =
            entries.firstOrNull { it.codigo == raw || it.name == raw }
    }
}

@Keep
@IgnoreExtraProperties
data class PedidoAjuda(
    @DocumentId val id: String = "",
    val userId: String = "",
    val protocolo: String = "",
    val categoria: String = CategoriaAjuda.CADEIRA_RODAS.name,
    val nomeCompleto: String = "",
    val status: String = StatusPedido.EM_ANALISE.name,
    val statusObservacao: String? = null,
    val enderecoCompleto: String? = null,
    val telefone: String? = null,
    val pesoKg: Double? = null,
    val tempoAmputacao: String? = null,
    val detalheProtese: String? = null,
    val tamanhoFralda: String? = null,
    val nomeMedicacao: String? = null,
    val fotoDocumentoBase64: String? = null,
    val fotoDocumentoLabel: String? = null,
    val observacoes: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun categoriaEnum(): CategoriaAjuda = CategoriaAjuda.fromRaw(categoria)
    fun statusEnum(): StatusPedido = StatusPedido.fromRaw(status)
}

enum class TipoCadastroApoio(
    val titulo: String,
    val subtitulo: String,
    val prefixoProtocolo: String
) {
    VOLUNTARIO(
        titulo = "Cadastro de Voluntário",
        subtitulo = "Ajude em entregas, triagem social, captação ou eventos da ONG",
        prefixoProtocolo = "VOL"
    ),
    DOADOR(
        titulo = "Cadastro de Doador / Parceiro",
        subtitulo = "Doe cadeiras de rodas, camas, muletas, fraldas ou medicações",
        prefixoProtocolo = "DOA"
    );

    companion object {
        fun fromRaw(raw: String?): TipoCadastroApoio =
            entries.firstOrNull { it.name == raw } ?: VOLUNTARIO
    }
}

@Keep
@IgnoreExtraProperties
data class CadastroApoio(
    @DocumentId val id: String = "",
    val userId: String = "",
    val protocolo: String = "",
    val tipo: String = TipoCadastroApoio.VOLUNTARIO.name,
    val nomeCompleto: String = "",
    val telefone: String = "",
    val cidadeBairro: String = "",
    val areaOuItens: String = "",
    val disponibilidade: String? = null,
    val observacoes: String? = null,
    val status: String = "RECEBIDO",
    @ServerTimestamp val createdAt: Timestamp? = null
) {
    fun tipoEnum(): TipoCadastroApoio = TipoCadastroApoio.fromRaw(tipo)
}

