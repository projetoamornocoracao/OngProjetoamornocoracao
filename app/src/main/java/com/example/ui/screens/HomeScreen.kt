package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.model.CategoriaAjuda
import com.example.model.GaleriaFotoItem
import com.example.model.GrupoFormulario
import com.example.model.OngShowcaseData
import com.example.model.ResumoStatusPedidos
import com.example.model.TipoCadastroApoio
import com.example.ui.components.AcessoRapidoCategoriasStrip
import com.example.ui.components.CarrosselDepoimentos
import com.example.ui.components.CategoriaBentoCard
import com.example.ui.components.DoacaoPixCard
import com.example.ui.components.GaleriaPhotoCard
import com.example.ui.components.HeroBannerCard
import com.example.ui.components.ImpactoBannerCard
import com.example.ui.components.OpcoesCadastroSection
import com.example.ui.components.PilaresConfiancaSection
import com.example.ui.components.RedesSociaisOngCard
import com.example.ui.components.ResumoStatusInfoCard

private enum class FiltroCatalogo(val label: String) {
    TODOS("Todos (8)"),
    MOBILIDADE("Mobilidade & Leito"),
    PROTESE("Prótese Sob Medida"),
    FRALDAS("Fraldas Geriátricas"),
    MEDICACOES("Medicações")
}

@Composable
fun HomeScreen(
    userDisplayName: String?,
    resumoStatus: ResumoStatusPedidos,
    onSolicitarCategoria: (CategoriaAjuda) -> Unit,
    onAbrirCadastroApoio: (TipoCadastroApoio) -> Unit,
    onVerMeusPedidos: () -> Unit,
    onFeedback: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val primeiroNome = userDisplayName
        ?.trim()
        ?.split(" ")
        ?.firstOrNull()
        ?.takeIf { it.isNotBlank() }
        ?: "Amigo(a)"

    var filtroSelecionado by remember { mutableStateOf(FiltroCatalogo.TODOS) }
    var fotoAmpliada by remember { mutableStateOf<GaleriaFotoItem?>(null) }
    var mostrarDialogDoar by remember { mutableStateOf(false) }

    val categoriasFiltradas = remember(filtroSelecionado) {
        when (filtroSelecionado) {
            FiltroCatalogo.TODOS -> CategoriaAjuda.entries
            FiltroCatalogo.MOBILIDADE -> CategoriaAjuda.entries.filter { it.grupo == GrupoFormulario.MOBILIDADE_LEITO }
            FiltroCatalogo.PROTESE -> CategoriaAjuda.entries.filter { it.grupo == GrupoFormulario.PROTESE_PERNA }
            FiltroCatalogo.FRALDAS -> CategoriaAjuda.entries.filter { it.grupo == GrupoFormulario.FRALDAS_GERIATRICAS }
            FiltroCatalogo.MEDICACOES -> CategoriaAjuda.entries.filter { it.grupo == GrupoFormulario.MEDICACOES }
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 680.dp
        val paresCategorias = remember(categoriasFiltradas) {
            categoriasFiltradas.chunked(2)
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Novo Hero Portal PANC com logo e foto emoldurada
            item {
                Column(modifier = Modifier.widthIn(max = 820.dp)) {
                    HeroBannerCard(
                        primeiroNome = primeiroNome,
                        totalPedidosAtivos = resumoStatus.totalAtivos,
                        onSolicitarClick = { onSolicitarCategoria(CategoriaAjuda.CADEIRA_RODAS) },
                        onVerPedidosClick = onVerMeusPedidos
                    )
                }
            }

            // 2. Opções de Cadastro (Beneficiário, Voluntário e Doador)
            item {
                Column(modifier = Modifier.widthIn(max = 820.dp)) {
                    OpcoesCadastroSection(
                        onBeneficiarioClick = { onSolicitarCategoria(CategoriaAjuda.CADEIRA_RODAS) },
                        onVoluntarioClick = { onAbrirCadastroApoio(TipoCadastroApoio.VOLUNTARIO) },
                        onDoadorClick = { onAbrirCadastroApoio(TipoCadastroApoio.DOADOR) }
                    )
                }
            }

            // 3. Acesso Rápido (Squircle Dock das 8 categorias)
            item {
                Column(modifier = Modifier.widthIn(max = 820.dp)) {
                    AcessoRapidoCategoriasStrip(
                        onSelecionarCategoria = onSolicitarCategoria
                    )
                }
            }

            // 4. Status Dinâmico + Painel Unificado de Impacto & Passo a Passo
            item {
                Column(
                    modifier = Modifier.widthIn(max = 820.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ResumoStatusInfoCard(
                        resumoStatus = resumoStatus,
                        onSolicitarClick = { onSolicitarCategoria(CategoriaAjuda.CADEIRA_RODAS) },
                        onVerPedidosClick = onVerMeusPedidos
                    )
                    ImpactoBannerCard()
                }
            }

            // 4. Catálogo Detalhado em Cards Bento Adaptáveis
            item {
                Column(
                    modifier = Modifier
                        .widthIn(max = 820.dp)
                        .fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Solicitar Auxílio por Categoria",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Veja os requisitos de cada auxílio e inicie seu pedido",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "100% Gratuito",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FiltroCatalogo.entries.forEach { filtro ->
                            FilterChip(
                                selected = filtroSelecionado == filtro,
                                onClick = { filtroSelecionado = filtro },
                                label = { Text(filtro.label) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    }
                }
            }

            if (isWide) {
                items(paresCategorias, key = { pair -> pair.joinToString("_") { it.name } }) { pair ->
                    Row(
                        modifier = Modifier
                            .widthIn(max = 820.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        pair.forEach { categoria ->
                            CategoriaBentoCard(
                                categoria = categoria,
                                onClick = { onSolicitarCategoria(categoria) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (pair.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            } else {
                items(categoriasFiltradas, key = { it.name }) { categoria ->
                    CategoriaBentoCard(
                        categoria = categoria,
                        onClick = { onSolicitarCategoria(categoria) },
                        modifier = Modifier.widthIn(max = 820.dp)
                    )
                }
            }

            // 5. Pilares de Confiança & Acolhimento
            item {
                Column(modifier = Modifier.widthIn(max = 820.dp)) {
                    PilaresConfiancaSection()
                }
            }

            // 6. Carrossel de Depoimentos com Fotos & Relatos
            item {
                Column(
                    modifier = Modifier
                        .widthIn(max = 820.dp)
                        .fillMaxWidth()
                ) {
                    CarrosselDepoimentos(
                        depoimentos = OngShowcaseData.depoimentos
                    )
                }
            }

            // 7. Galeria de Fotos & Ações
            item {
                Column(
                    modifier = Modifier
                        .widthIn(max = 820.dp)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PhotoLibrary,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Column {
                            Text(
                                text = "Galeria de Ações & Entregas",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Toque nas fotos para ampliar e conhecer nosso trabalho",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OngShowcaseData.galeriaFotos.forEach { foto ->
                            GaleriaPhotoCard(
                                foto = foto,
                                onClick = { fotoAmpliada = foto }
                            )
                        }
                    }
                }
            }

            // 8. Doação via Pix (21980051611) & Redes Sociais (@projetoamornocoracao)
            item {
                Column(
                    modifier = Modifier.widthIn(max = 820.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    DoacaoPixCard(
                        onDoarItensClick = { onAbrirCadastroApoio(TipoCadastroApoio.DOADOR) },
                        onPixCopiado = onFeedback
                    )

                    RedesSociaisOngCard()

                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { mostrarDialogDoar = true },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("home_donate_button")
                            ) {
                                Icon(Icons.Filled.VolunteerActivism, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Como Doar")
                            }

                            Button(
                                onClick = {
                                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(
                                            Intent.EXTRA_TEXT,
                                            "Conheça a ONG Projeto Amor no Coração (PANC)! Pix Celular: 21980051611. Instagram e Facebook: @projetoamornocoracao. Ajudamos gratuitamente com cadeira de rodas, cadeira higiênica, muletas, andadores, camas hospitalares, próteses de perna sob medida, fraldas geriátricas e medicações."
                                        )
                                    }
                                    context.startActivity(Intent.createChooser(shareIntent, "Compartilhar Projeto Amor no Coração"))
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("home_share_button")
                            ) {
                                Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Compartilhar")
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(72.dp))
            }
        }
    }

    // Lightbox Dialog for Gallery Photos
    fotoAmpliada?.let { foto ->
        Dialog(onDismissRequest = { fotoAmpliada = null }) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column {
                    Box {
                        Image(
                            painter = painterResource(id = foto.imageRes),
                            contentDescription = foto.titulo,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(240.dp)
                        )
                        IconButton(
                            onClick = { fotoAmpliada = null },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(8.dp)
                                .background(Color.Black.copy(alpha = 0.55f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Fechar foto",
                                tint = Color.White
                            )
                        }
                    }
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = foto.tag,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = foto.titulo,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = foto.legenda,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }

    if (mostrarDialogDoar) {
        AlertDialog(
            onDismissRequest = { mostrarDialogDoar = false },
            title = { Text("Como apoiar o Projeto Amor no Coração") },
            text = {
                Text(
                    "Recebemos doações de cadeiras de rodas, cadeiras higiênicas, muletas, andadores, camas hospitalares, fraldas geriátricas (P, M, G, XG e XXG) e medicações dentro da validade. Cada item doado passa por revisão e é entregue gratuitamente a uma família cadastrada."
                )
            },
            confirmButton = {
                Button(onClick = { mostrarDialogDoar = false }) {
                    Text("Entendi")
                }
            }
        )
    }
}
