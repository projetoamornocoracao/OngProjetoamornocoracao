package com.example.model

import androidx.annotation.DrawableRes
import com.example.R

data class GaleriaFotoItem(
    val id: String,
    val titulo: String,
    val legenda: String,
    val tag: String,
    @param:DrawableRes val imageRes: Int
)

data class DepoimentoItem(
    val id: String,
    val nome: String,
    val cidade: String,
    val auxilioRecebido: String,
    val relato: String,
    val iniciais: String,
    val dataEntrega: String,
    @param:DrawableRes val fotoRes: Int
)

data class FaqItem(
    val pergunta: String,
    val resposta: String
)

object OngShowcaseData {
    val galeriaFotos = listOf(
        GaleriaFotoItem(
            id = "foto_entrega",
            titulo = "Entrega de Cadeira de Rodas",
            legenda = "Nossos voluntários realizam entregas gratuitas diretamente na casa das famílias cadastradas.",
            tag = "Ação em Campo",
            imageRes = R.drawable.img_entrega_solidaria
        ),
        GaleriaFotoItem(
            id = "foto_acolhimento",
            titulo = "Rede de Apoio e Mobilidade",
            legenda = "Equipamentos higienizados, revisados e adaptados ao peso e necessidade de cada beneficiário.",
            tag = "Cuidado Integral",
            imageRes = R.drawable.img_hero_banner
        ),
        GaleriaFotoItem(
            id = "foto_farmacia",
            titulo = "Medicações e Fraldas Geriátricas",
            legenda = "Triagem ágil com receita médica atualizada e kits de higiene para uso contínuo.",
            tag = "Saúde Solidária",
            imageRes = R.drawable.img_transparency_care
        ),
        GaleriaFotoItem(
            id = "foto_coracao",
            titulo = "Acolhimento Humanizado PANC",
            legenda = "Mais de mil famílias atendidas com respeito, transparência e solidariedade.",
            tag = "Projeto Amor no Coração",
            imageRes = R.drawable.img_welcome_care
        )
    )

    val depoimentos = listOf(
        DepoimentoItem(
            id = "dep_1",
            nome = "Dona Maria Helena",
            cidade = "São Paulo • SP",
            auxilioRecebido = "Cadeira de Rodas + Higiênica",
            relato = "Depois da cirurgia do meu esposo não tínhamos condições de comprar os equipamentos. O Projeto Amor no Coração nos acolheu com tanto carinho e entregou tudo higienizado em poucos dias.",
            iniciais = "MH",
            dataEntrega = "Entregue em Out/2026",
            fotoRes = R.drawable.img_entrega_solidaria
        ),
        DepoimentoItem(
            id = "dep_2",
            nome = "Carlos Eduardo",
            cidade = "Guarulhos • SP",
            auxilioRecebido = "Prótese de Perna Sob Medida",
            relato = "Esperei dois anos até conhecer a ONG. Informei meu tempo de amputação pelo app, passei pela avaliação técnica de medidas e hoje voltei a caminhar com minha família.",
            iniciais = "CE",
            dataEntrega = "Entregue em Set/2026",
            fotoRes = R.drawable.img_hero_banner
        ),
        DepoimentoItem(
            id = "dep_3",
            nome = "Fernanda Ribeiro",
            cidade = "Osasco • SP",
            auxilioRecebido = "Cama Hospitalar e Fraldas G",
            relato = "A cama hospitalar e as fraldas geriátricas trouxeram dignidade para o cuidado da minha mãe em casa. Equipe séria, transparente e muito atenciosa do início ao fim.",
            iniciais = "FR",
            dataEntrega = "Entregue em Out/2026",
            fotoRes = R.drawable.img_welcome_care
        ),
        DepoimentoItem(
            id = "dep_4",
            nome = "Sr. Sebastião Alves",
            cidade = "Santo André • SP",
            auxilioRecebido = "Medicações e Andador",
            relato = "Enviei a foto da receita atualizada pelo aplicativo e recebi orientação rápida no telefone. Esse projeto transforma vidas de verdade com respeito e transparência!",
            iniciais = "SA",
            dataEntrega = "Entregue em Nov/2026",
            fotoRes = R.drawable.img_transparency_care
        )
    )

    val perguntasFrequentes = listOf(
        FaqItem(
            pergunta = "Os equipamentos e medicações têm algum custo?",
            resposta = "Não. Todo o atendimento da ONG Projeto Amor no Coração (PANC) é 100% gratuito para as famílias assistidas."
        ),
        FaqItem(
            pergunta = "Por que preciso informar o peso e enviar foto da frente do RG?",
            resposta = "O peso garante que a cadeira de rodas, higiênica, muleta, andador ou cama hospitalar suporte o paciente com total segurança. A foto da frente do RG valida o cadastro do beneficiário."
        ),
        FaqItem(
            pergunta = "Como funciona o pedido de prótese de perna sob medida?",
            resposta = "Você informa nome completo, telefone e tempo de amputação. Nossa equipe técnica entra em contato para agendar a avaliação de medidas personalizadas."
        ),
        FaqItem(
            pergunta = "Posso doar equipamentos ou fraldas para a ONG?",
            resposta = "Sim! Na aba A ONG ou pelo botão Quero Apoiar na tela inicial você pode consultar como doar cadeiras, muletas, fraldas geriátricas ou compartilhar o projeto."
        )
    )

    fun subOpcoesPorCategoria(categoria: CategoriaAjuda): List<String> = when (categoria) {
        CategoriaAjuda.CADEIRA_RODAS -> listOf("Padrão Adulto", "Reforçada (Obeso)", "Infantil / Juvenil")
        CategoriaAjuda.CADEIRA_HIGIENICA -> listOf("Com Rodízios", "Dobrável", "Reforçada")
        CategoriaAjuda.MULETAS -> listOf("Canadense (Antebraço)", "Axilar (Par)")
        CategoriaAjuda.ANDADOR -> listOf("Fixo em Alumínio", "Articulado", "Com Rodas Dianteiras")
        CategoriaAjuda.CAMA_HOSPITALAR -> listOf("Manual 2/3 Movimentos", "Motorizada", "Com Colchão Casca de Ovo")
        CategoriaAjuda.PROTESE_PERNA -> listOf("Abaixo do Joelho (Transtibial)", "Acima do Joelho (Transfemoral)", "Bilateral")
        CategoriaAjuda.FRALDAS_GERIATRICAS -> listOf("Uso Diurno", "Uso Noturno / Alta Absorção")
        CategoriaAjuda.MEDICACOES -> listOf("Uso Contínuo", "Pós-Operatório", "Tratamento Especial")
    }
}
