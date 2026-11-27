package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Diversity3
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.CadastroApoio
import com.example.model.PedidoAjuda
import com.example.model.StatusPedido
import com.example.model.TipoCadastroApoio
import com.example.ui.PedidosUiState
import com.example.ui.components.StatusBadge
import com.example.ui.components.categoriaAccent
import com.example.ui.components.formatarTimestamp
import com.example.ui.theme.OnTerracottaContainer
import com.example.ui.theme.OnTerracottaContainerDark
import com.example.ui.theme.TerracottaContainer
import com.example.ui.theme.TerracottaContainerDark
import com.example.util.ImageAttachmentHelper

private enum class AbaRegistros {
    PEDIDOS,
    CADASTROS_APOIO
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeusPedidosScreen(
    state: PedidosUiState,
    cadastrosApoio: List<CadastroApoio>,
    onNovoPedido: () -> Unit,
    onNovoCadastroApoio: (TipoCadastroApoio) -> Unit,
    onEditarPedido: (PedidoAjuda) -> Unit,
    onConfirmarEntrega: (String) -> Unit,
    onCancelarPedido: (String) -> Unit,
    onExcluirPedido: (String) -> Unit,
    onExcluirCadastroApoio: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var abaRegistros by remember { mutableStateOf(AbaRegistros.PEDIDOS) }
    var statusFiltro by remember { mutableStateOf<StatusPedido?>(null) }
    var pedidoSelecionado by remember { mutableStateOf<PedidoAjuda?>(null) }
    var pedidoParaExcluir by remember { mutableStateOf<PedidoAjuda?>(null) }
    var pedidoParaCancelar by remember { mutableStateOf<PedidoAjuda?>(null) }
    var pedidoParaConfirmarEntrega by remember { mutableStateOf<PedidoAjuda?>(null) }
    var cadastroParaExcluir by remember { mutableStateOf<CadastroApoio?>(null) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        when (state) {
            is PedidosUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Carregando seus pedidos...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            is PedidosUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier.widthIn(max = 460.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ErrorOutline,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Não foi possível carregar os pedidos",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = state.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            is PedidosUiState.Success -> {
                val todosPedidos = state.pedidos
                val emAnaliseCount = todosPedidos.count { it.statusEnum() == StatusPedido.EM_ANALISE }
                val aprovadosCount = todosPedidos.count { it.statusEnum() == StatusPedido.APROVADO }
                val entreguesCount = todosPedidos.count { it.statusEnum() == StatusPedido.ENTREGUE }

                val filtrados = remember(todosPedidos, statusFiltro) {
                    if (statusFiltro == null) todosPedidos
                    else todosPedidos.filter { it.statusEnum() == statusFiltro }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    item {
                        Column(
                            modifier = Modifier
                                .widthIn(max = 760.dp)
                                .fillMaxWidth()
                        ) {
                            Text(
                                text = "Meus Pedidos",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Acompanhe cada solicitação enviada à equipe do Projeto Amor no Coração.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilterChip(
                                    selected = abaRegistros == AbaRegistros.PEDIDOS,
                                    onClick = { abaRegistros = AbaRegistros.PEDIDOS },
                                    label = { Text("Pedidos (${todosPedidos.size})") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier.weight(1f)
                                )
                                FilterChip(
                                    selected = abaRegistros == AbaRegistros.CADASTROS_APOIO,
                                    onClick = { abaRegistros = AbaRegistros.CADASTROS_APOIO },
                                    label = { Text("Voluntário / Doador (${cadastrosApoio.size})") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            if (abaRegistros == AbaRegistros.PEDIDOS) {
                                Spacer(modifier = Modifier.height(12.dp))

                                // Status Summary Dashboard Strip
                                val isDark = isSystemInDarkTheme()
                                val amberBg = if (isDark) TerracottaContainerDark else TerracottaContainer
                                val amberFg = if (isDark) OnTerracottaContainerDark else OnTerracottaContainer

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    ResumoStatCard(
                                        valor = emAnaliseCount.toString(),
                                        label = "Em análise",
                                        bg = amberBg,
                                        fg = amberFg,
                                        modifier = Modifier.weight(1f)
                                    )
                                    ResumoStatCard(
                                        valor = aprovadosCount.toString(),
                                        label = "Aprovados",
                                        bg = MaterialTheme.colorScheme.tertiaryContainer,
                                        fg = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.weight(1f)
                                    )
                                    ResumoStatCard(
                                        valor = entreguesCount.toString(),
                                        label = "Entregues",
                                        bg = MaterialTheme.colorScheme.secondaryContainer,
                                        fg = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.weight(1f)
                                    )
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FilterChip(
                                        selected = statusFiltro == null,
                                        onClick = { statusFiltro = null },
                                        label = { Text("Todos (${todosPedidos.size})") }
                                    )
                                    StatusPedido.entries.forEach { st ->
                                        val count = todosPedidos.count { it.statusEnum() == st }
                                        FilterChip(
                                            selected = statusFiltro == st,
                                            onClick = { statusFiltro = st },
                                            label = { Text("${st.label} ($count)") }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (abaRegistros == AbaRegistros.CADASTROS_APOIO) {
                        if (cadastrosApoio.isEmpty()) {
                            item {
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainer,
                                    shape = RoundedCornerShape(24.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier
                                        .widthIn(max = 760.dp)
                                        .fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(24.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Diversity3,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(44.dp)
                                        )
                                        Text(
                                            text = "Nenhum cadastro de voluntário ou doador",
                                            style = MaterialTheme.typography.titleMedium,
                                            textAlign = TextAlign.Center
                                        )
                                        Text(
                                            text = "Cadastre-se para ajudar como voluntário ou disponibilizar equipamentos, fraldas e medicações para doação.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            textAlign = TextAlign.Center
                                        )
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            Button(
                                                onClick = { onNovoCadastroApoio(TipoCadastroApoio.VOLUNTARIO) },
                                                shape = RoundedCornerShape(14.dp),
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .height(48.dp)
                                            ) {
                                                Text("Voluntário")
                                            }
                                            OutlinedButton(
                                                onClick = { onNovoCadastroApoio(TipoCadastroApoio.DOADOR) },
                                                shape = RoundedCornerShape(14.dp),
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .height(48.dp)
                                            ) {
                                                Text("Doador")
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            items(cadastrosApoio, key = { it.id.ifBlank { it.protocolo } }) { cadastro ->
                                Box(modifier = Modifier.widthIn(max = 760.dp)) {
                                    CadastroApoioCard(
                                        cadastro = cadastro,
                                        onDeleteClick = { cadastroParaExcluir = cadastro }
                                    )
                                }
                            }
                        }
                    } else if (filtrados.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier
                                    .widthIn(max = 760.dp)
                                    .fillMaxWidth()
                                    .padding(vertical = 24.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainer,
                                    shape = RoundedCornerShape(24.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(28.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Inbox,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(48.dp)
                                        )
                                        Spacer(modifier = Modifier.height(12.dp))
                                        Text(
                                            text = if (todosPedidos.isEmpty()) {
                                                "Você ainda não enviou pedidos"
                                            } else {
                                                "Nenhum pedido neste filtro"
                                            },
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = "Quando precisar de cadeira de rodas, prótese, cama hospitalar, fraldas ou medicação, nossa equipe está pronta para acolher.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            textAlign = TextAlign.Center
                                        )
                                        Spacer(modifier = Modifier.height(16.dp))
                                        Button(
                                            onClick = onNovoPedido,
                                            shape = RoundedCornerShape(14.dp),
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("empty_new_request_button")
                                        ) {
                                            Icon(Icons.Filled.AddCircle, contentDescription = null)
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text("Fazer um Pedido")
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        items(filtrados, key = { it.id.ifBlank { it.protocolo } }) { pedido ->
                            Box(modifier = Modifier.widthIn(max = 760.dp)) {
                                PedidoCard(
                                    pedido = pedido,
                                    onClick = { pedidoSelecionado = pedido }
                                )
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(72.dp))
                    }
                }
            }
        }
    }

    pedidoSelecionado?.let { pedido ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val decodedImage = remember(pedido.fotoDocumentoBase64) {
            ImageAttachmentHelper.decodeBase64ToImageBitmap(pedido.fotoDocumentoBase64)
        }
        val status = pedido.statusEnum()
        val categoria = pedido.categoriaEnum()

        ModalBottomSheet(
            onDismissRequest = { pedidoSelecionado = null },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = pedido.protocolo,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    StatusBadge(status = status)
                }

                Text(
                    text = categoria.titulo,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Registrado em ${formatarTimestamp(pedido.createdAt)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Visual Status Timeline & Transparency Card
                if (status != StatusPedido.CANCELADO) {
                    StatusTimelineBar(status = status)
                }

                StatusTransparenciaCard(pedido = pedido, status = status)

                HorizontalDivider()

                DetalheLinha("Beneficiário", pedido.nomeCompleto)
                pedido.telefone?.let { DetalheLinha("Telefone / WhatsApp", it) }
                pedido.enderecoCompleto?.let { DetalheLinha("Endereço completo", it) }
                pedido.pesoKg?.let {
                    val pesoFormatado = if (it % 1.0 == 0.0) "${it.toInt()} kg" else "$it kg"
                    DetalheLinha("Peso da pessoa", pesoFormatado)
                }
                pedido.tempoAmputacao?.let { DetalheLinha("Tempo de amputação", it) }
                pedido.detalheProtese?.let { DetalheLinha("Detalhes da prótese", it) }
                pedido.tamanhoFralda?.let { DetalheLinha("Tamanho da fralda", it) }
                pedido.nomeMedicacao?.let { DetalheLinha("Medicação informada", it) }
                pedido.observacoes?.let { DetalheLinha("Observações", it) }

                if (decodedImage != null) {
                    Text(
                        text = pedido.fotoDocumentoLabel ?: "Documento anexado",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Image(
                        bitmap = decodedImage,
                        contentDescription = pedido.fotoDocumentoLabel ?: "Documento anexado",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                if (status == StatusPedido.APROVADO) {
                    Button(
                        onClick = {
                            pedidoParaConfirmarEntrega = pedido
                            pedidoSelecionado = null
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.tertiary,
                            contentColor = MaterialTheme.colorScheme.onTertiary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("confirm_delivery_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocalShipping,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Confirmar entrega recebida")
                    }
                }

                if (status == StatusPedido.EM_ANALISE) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                pedidoSelecionado = null
                                onEditarPedido(pedido)
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("edit_pedido_button")
                        ) {
                            Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Editar")
                        }

                        OutlinedButton(
                            onClick = {
                                pedidoParaCancelar = pedido
                                pedidoSelecionado = null
                            },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = MaterialTheme.colorScheme.error
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("cancel_pedido_button")
                        ) {
                            Icon(Icons.Filled.Cancel, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Cancelar")
                        }
                    }
                }

                TextButton(
                    onClick = {
                        pedidoParaExcluir = pedido
                        pedidoSelecionado = null
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("delete_pedido_button")
                ) {
                    Icon(Icons.Filled.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Excluir registro")
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    pedidoParaCancelar?.let { pedido ->
        AlertDialog(
            onDismissRequest = { pedidoParaCancelar = null },
            title = { Text("Cancelar solicitação?") },
            text = {
                Text("Deseja cancelar o pedido ${pedido.protocolo} (${pedido.categoriaEnum().titulo})?")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onCancelarPedido(pedido.id)
                        pedidoParaCancelar = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Sim, cancelar")
                }
            },
            dismissButton = {
                TextButton(onClick = { pedidoParaCancelar = null }) {
                    Text("Manter")
                }
            }
        )
    }

    pedidoParaConfirmarEntrega?.let { pedido ->
        AlertDialog(
            onDismissRequest = { pedidoParaConfirmarEntrega = null },
            title = { Text("Confirmar entrega?") },
            text = {
                Text("Confirma que o auxílio do pedido ${pedido.protocolo} (${pedido.categoriaEnum().titulo}) já foi entregue ao beneficiário?")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onConfirmarEntrega(pedido.id)
                        pedidoParaConfirmarEntrega = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.tertiary,
                        contentColor = MaterialTheme.colorScheme.onTertiary
                    )
                ) {
                    Text("Sim, confirmar entrega")
                }
            },
            dismissButton = {
                TextButton(onClick = { pedidoParaConfirmarEntrega = null }) {
                    Text("Voltar")
                }
            }
        )
    }

    pedidoParaExcluir?.let { pedido ->
        AlertDialog(
            onDismissRequest = { pedidoParaExcluir = null },
            title = { Text("Excluir registro?") },
            text = {
                Text("Esta ação removerá permanentemente o pedido ${pedido.protocolo} do seu histórico.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onExcluirPedido(pedido.id)
                        pedidoParaExcluir = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Excluir")
                }
            },
            dismissButton = {
                TextButton(onClick = { pedidoParaExcluir = null }) {
                    Text("Voltar")
                }
            }
        )
    }

    cadastroParaExcluir?.let { cadastro ->
        AlertDialog(
            onDismissRequest = { cadastroParaExcluir = null },
            title = { Text("Remover cadastro?") },
            text = {
                Text("Deseja remover o cadastro ${cadastro.protocolo} (${cadastro.tipoEnum().titulo})?")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onExcluirCadastroApoio(cadastro.id)
                        cadastroParaExcluir = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Remover")
                }
            },
            dismissButton = {
                TextButton(onClick = { cadastroParaExcluir = null }) {
                    Text("Voltar")
                }
            }
        )
    }
}

@Composable
private fun CadastroApoioCard(
    cadastro: CadastroApoio,
    onDeleteClick: () -> Unit
) {
    val tipo = cadastro.tipoEnum()
    val isVoluntario = tipo == TipoCadastroApoio.VOLUNTARIO
    val bgIcon = if (isVoluntario) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.tertiaryContainer
    val fgIcon = if (isVoluntario) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onTertiaryContainer

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cadastro_card_${cadastro.protocolo}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(13.dp))
                            .background(bgIcon),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isVoluntario) Icons.Filled.Diversity3 else Icons.Filled.Inventory2,
                            contentDescription = null,
                            tint = fgIcon,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column {
                        Text(
                            text = tipo.titulo,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${cadastro.protocolo} • ${formatarTimestamp(cadastro.createdAt)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(onClick = onDeleteClick) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "Remover cadastro",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
            Text(
                text = "${cadastro.nomeCompleto} • ${cadastro.telefone}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = if (isVoluntario) "Atuação: ${cadastro.areaOuItens}" else "Itens: ${cadastro.areaOuItens}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Local: ${cadastro.cidadeBairro}" +
                    (cadastro.disponibilidade?.let { " • Disponibilidade: $it" } ?: ""),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            cadastro.observacoes?.takeIf { it.isNotBlank() }?.let { obs ->
                Text(
                    text = obs,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ResumoStatCard(
    valor: String,
    label: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = bg,
        contentColor = fg,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = valor,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = fg.copy(alpha = 0.88f)
            )
        }
    }
}

@Composable
private fun StatusTimelineBar(status: StatusPedido) {
    val activeStep = when (status) {
        StatusPedido.EM_ANALISE -> 1
        StatusPedido.APROVADO -> 2
        StatusPedido.ENTREGUE -> 3
        StatusPedido.CANCELADO -> 0
    }
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TimelineStep("Recebido", done = activeStep >= 1, modifier = Modifier.weight(1f))
            TimelineStep("Em análise", done = activeStep >= 1, modifier = Modifier.weight(1f))
            TimelineStep("Aprovado", done = activeStep >= 2, modifier = Modifier.weight(1f))
            TimelineStep("Entregue", done = activeStep >= 3, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
private fun TimelineStep(label: String, done: Boolean, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .background(
                    if (done) MaterialTheme.colorScheme.tertiaryContainer
                    else MaterialTheme.colorScheme.surfaceVariant
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (done) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                contentDescription = null,
                tint = if (done) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outline,
                modifier = Modifier.size(16.dp)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (done) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun PedidoCard(
    pedido: PedidoAjuda,
    onClick: () -> Unit
) {
    val categoria = pedido.categoriaEnum()
    val status = pedido.statusEnum()
    val accent = categoriaAccent(categoria)

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pedido_card_${pedido.protocolo}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(13.dp))
                            .background(accent.containerColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = accent.icon,
                            contentDescription = null,
                            tint = accent.contentColor,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column {
                        Text(
                            text = categoria.titulo,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${pedido.protocolo} • ${formatarTimestamp(pedido.createdAt)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                StatusBadge(status = status)
            }

            Text(
                text = "Beneficiário: ${pedido.nomeCompleto}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )

            val resumoEspecifico = buildString {
                pedido.pesoKg?.let {
                    val peso = if (it % 1.0 == 0.0) "${it.toInt()} kg" else "$it kg"
                    append("Peso: $peso")
                }
                pedido.tempoAmputacao?.let {
                    if (isNotEmpty()) append(" • ")
                    append("Amputação: $it")
                }
                pedido.tamanhoFralda?.let {
                    if (isNotEmpty()) append(" • ")
                    append("Tamanho: $it")
                }
                pedido.nomeMedicacao?.let {
                    if (isNotEmpty()) append(" • ")
                    append("Medicação: $it")
                }
            }

            if (resumoEspecifico.isNotBlank()) {
                Text(
                    text = resumoEspecifico,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Bloco transparente de progresso e observação do status no cartão
            val observacaoStatus = pedido.statusObservacao?.takeIf { it.isNotBlank() }
                ?: status.descricaoTransparencia
            val progressColor = when (status) {
                StatusPedido.EM_ANALISE -> MaterialTheme.colorScheme.secondary
                StatusPedido.APROVADO -> MaterialTheme.colorScheme.tertiary
                StatusPedido.ENTREGUE -> MaterialTheme.colorScheme.primary
                StatusPedido.CANCELADO -> MaterialTheme.colorScheme.outline
            }
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (status != StatusPedido.CANCELADO) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Etapa ${status.etapa} de 3 • ${status.label}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = progressColor
                            )
                            Text(
                                text = "Atualizado em ${formatarTimestamp(pedido.updatedAt ?: pedido.createdAt)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        LinearProgressIndicator(
                            progress = { status.progresso },
                            color = progressColor,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(50))
                        )
                    } else {
                        Text(
                            text = "Atualizado em ${formatarTimestamp(pedido.updatedAt ?: pedido.createdAt)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = observacaoStatus,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (!pedido.fotoDocumentoBase64.isNullOrBlank()) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AttachFile,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "${pedido.fotoDocumentoLabel ?: "Documento"} anexado",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusTransparenciaCard(
    pedido: PedidoAjuda,
    status: StatusPedido
) {
    val observacao = pedido.statusObservacao?.takeIf { it.isNotBlank() }
        ?: status.descricaoTransparencia
    val timestampLabel = formatarTimestamp(pedido.updatedAt ?: pedido.createdAt)

    Surface(
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Transparência • ${status.label}",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = timestampLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = observacao,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DetalheLinha(rotulo: String, valor: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = rotulo,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = valor,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
