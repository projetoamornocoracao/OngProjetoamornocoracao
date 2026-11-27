package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Diversity3
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notes
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.model.TipoCadastroApoio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroApoioScreen(
    tipoInicial: TipoCadastroApoio,
    isSubmitting: Boolean,
    onBack: () -> Unit,
    onSubmit: (
        tipo: TipoCadastroApoio,
        nomeCompleto: String,
        telefone: String,
        cidadeBairro: String,
        areaOuItens: String,
        disponibilidade: String?,
        observacoes: String?
    ) -> Unit
) {
    BackHandler(enabled = !isSubmitting) {
        onBack()
    }

    var tipo by remember(tipoInicial) { mutableStateOf(tipoInicial) }
    var nomeCompleto by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }
    var cidadeBairro by remember { mutableStateOf("") }
    var areaOuItens by remember { mutableStateOf("") }
    var disponibilidade by remember { mutableStateOf("") }
    var observacoes by remember { mutableStateOf("") }
    var erroValidacao by remember { mutableStateOf<String?>(null) }

    val sugestoesAreaOuItens = remember(tipo) {
        if (tipo == TipoCadastroApoio.VOLUNTARIO) {
            listOf(
                "Entregas e Logística",
                "Triagem Social",
                "Captação de Doações",
                "Higienização de Itens",
                "Eventos e Divulgação"
            )
        } else {
            listOf(
                "Cadeira de Rodas",
                "Cama Hospitalar",
                "Muletas / Andador",
                "Fraldas Geriátricas",
                "Medicações na Validade"
            )
        }
    }

    val sugestoesDisponibilidade = remember {
        listOf("Manhã", "Tarde", "Fins de semana", "Flexível")
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text(tipo.titulo) },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        enabled = !isSubmitting,
                        modifier = Modifier.testTag("cadastro_apoio_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .imePadding()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Tipo de cadastro",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TipoCadastroApoio.entries.forEach { opcao ->
                                val selected = tipo == opcao
                                FilterChip(
                                    selected = selected,
                                    onClick = {
                                        tipo = opcao
                                        areaOuItens = ""
                                        erroValidacao = null
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = if (opcao == TipoCadastroApoio.VOLUNTARIO) {
                                                Icons.Filled.Diversity3
                                            } else {
                                                Icons.Filled.Inventory2
                                            },
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    },
                                    label = {
                                        Text(
                                            if (opcao == TipoCadastroApoio.VOLUNTARIO) "Voluntário" else "Doador"
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                        selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                        Text(
                            text = tipo.subtitulo,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = nomeCompleto,
                            onValueChange = {
                                nomeCompleto = it
                                erroValidacao = null
                            },
                            label = { Text("Nome completo *") },
                            placeholder = { Text("Ex: João Pedro da Silva") },
                            leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("cadastro_nome_input")
                        )

                        OutlinedTextField(
                            value = telefone,
                            onValueChange = {
                                telefone = it
                                erroValidacao = null
                            },
                            label = { Text("Telefone / WhatsApp *") },
                            placeholder = { Text("Ex: (21) 99999-0000") },
                            leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("cadastro_telefone_input")
                        )

                        OutlinedTextField(
                            value = cidadeBairro,
                            onValueChange = {
                                cidadeBairro = it
                                erroValidacao = null
                            },
                            label = {
                                Text(
                                    if (tipo == TipoCadastroApoio.VOLUNTARIO) "Cidade e Bairro *"
                                    else "Endereço / Bairro para retirada *"
                                )
                            },
                            placeholder = { Text("Ex: Nova Iguaçu - Centro") },
                            leadingIcon = { Icon(Icons.Filled.LocationOn, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("cadastro_cidade_input")
                        )

                        Text(
                            text = if (tipo == TipoCadastroApoio.VOLUNTARIO) {
                                "Área de atuação *"
                            } else {
                                "Itens ou tipo de doação *"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            sugestoesAreaOuItens.forEach { sugestao ->
                                FilterChip(
                                    selected = areaOuItens.equals(sugestao, ignoreCase = true),
                                    onClick = {
                                        areaOuItens = sugestao
                                        erroValidacao = null
                                    },
                                    label = { Text(sugestao) }
                                )
                            }
                        }

                        OutlinedTextField(
                            value = areaOuItens,
                            onValueChange = {
                                areaOuItens = it
                                erroValidacao = null
                            },
                            label = {
                                Text(
                                    if (tipo == TipoCadastroApoio.VOLUNTARIO) "Descreva como deseja atuar *"
                                    else "Descreva os itens para doação *"
                                )
                            },
                            placeholder = {
                                Text(
                                    if (tipo == TipoCadastroApoio.VOLUNTARIO) "Ex: Entregas de equipamentos"
                                    else "Ex: Cadeira de rodas e 2 pacotes de fralda G"
                                )
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("cadastro_area_input")
                        )

                        if (tipo == TipoCadastroApoio.VOLUNTARIO) {
                            Text(
                                text = "Disponibilidade (opcional)",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                sugestoesDisponibilidade.forEach { disp ->
                                    FilterChip(
                                        selected = disponibilidade.equals(disp, ignoreCase = true),
                                        onClick = { disponibilidade = disp },
                                        label = { Text(disp) }
                                    )
                                }
                            }
                            OutlinedTextField(
                                value = disponibilidade,
                                onValueChange = { disponibilidade = it },
                                label = { Text("Horários ou dias disponíveis") },
                                leadingIcon = { Icon(Icons.Filled.Schedule, contentDescription = null) },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        OutlinedTextField(
                            value = observacoes,
                            onValueChange = { observacoes = it },
                            label = { Text("Observações complementares (opcional)") },
                            leadingIcon = { Icon(Icons.Filled.Notes, contentDescription = null) },
                            minLines = 2,
                            maxLines = 4,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                erroValidacao?.let { msg ->
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                Button(
                    onClick = {
                        when {
                            nomeCompleto.trim().length < 3 ->
                                erroValidacao = "Informe seu nome completo (mínimo 3 caracteres)."
                            telefone.trim().length < 8 ->
                                erroValidacao = "Informe um telefone ou WhatsApp válido."
                            cidadeBairro.trim().length < 3 ->
                                erroValidacao = "Informe sua cidade/bairro ou endereço."
                            areaOuItens.trim().length < 3 ->
                                erroValidacao = if (tipo == TipoCadastroApoio.VOLUNTARIO) {
                                    "Informe ou selecione uma área de atuação."
                                } else {
                                    "Informe os itens que deseja doar."
                                }
                            else -> onSubmit(
                                tipo,
                                nomeCompleto,
                                telefone,
                                cidadeBairro,
                                areaOuItens,
                                disponibilidade.takeIf { it.isNotBlank() },
                                observacoes.takeIf { it.isNotBlank() }
                            )
                        }
                    },
                    enabled = !isSubmitting,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("submit_cadastro_apoio_button")
                ) {
                    if (isSubmitting) {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.onSecondary,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Enviando cadastro...")
                    } else {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Enviar ${tipo.titulo}")
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
