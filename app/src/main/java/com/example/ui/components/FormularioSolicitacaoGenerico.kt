package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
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
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

/**
 * Componente Composable reutilizável para tela genérica de formulário de solicitação
 * construído com Material Design 3, contendo campos estilizados para Nome, Endereço e Telefone,
 * cabeçalho institucional, validação visual e slots extensíveis para campos específicos.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioSolicitacaoGenerico(
    tituloTela: String,
    nome: String,
    onNomeChange: (String) -> Unit,
    endereco: String,
    onEnderecoChange: (String) -> Unit,
    telefone: String,
    onTelefoneChange: (String) -> Unit,
    onBack: () -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
    subtituloHeader: String? = "PANC • Atendimento 100% gratuito",
    exibirEndereco: Boolean = true,
    enderecoObrigatorio: Boolean = true,
    telefoneObrigatorio: Boolean = true,
    nomeError: String? = null,
    enderecoError: String? = null,
    telefoneError: String? = null,
    observacoes: String = "",
    onObservacoesChange: ((String) -> Unit)? = null,
    validationBannerError: String? = null,
    isSubmitting: Boolean = false,
    submitEnabled: Boolean = true,
    textoBotaoEnviar: String = "Enviar Solicitação",
    headerContent: (@Composable ColumnScope.() -> Unit)? = null,
    extraFieldsContent: (@Composable ColumnScope.() -> Unit)? = null
) {
    val fieldShape = RoundedCornerShape(16.dp)
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = MaterialTheme.colorScheme.secondary,
        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
        focusedLabelColor = MaterialTheme.colorScheme.secondary,
        cursorColor = MaterialTheme.colorScheme.secondary,
        focusedLeadingIconColor = MaterialTheme.colorScheme.secondary,
        unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.65f)
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = tituloTela,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (!subtituloHeader.isNullOrBlank()) {
                                Text(
                                    text = subtituloHeader,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("form_back_button")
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
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .navigationBarsPadding()
                .imePadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                headerContent?.invoke(this)

                // Card agrupado com os campos principais: Nome, Endereço e Telefone
                ElevatedCard(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Dados do Solicitante",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Preencha com atenção para contato e entrega",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "Identificação",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }

                        // Campo Nome Completo
                        val nomeValido = nome.trim().length >= 3 && nomeError == null
                        OutlinedTextField(
                            value = nome,
                            onValueChange = onNomeChange,
                            label = { Text("Nome completo do beneficiário *") },
                            placeholder = { Text("Ex: Maria Aparecida da Silva") },
                            leadingIcon = {
                                Icon(Icons.Filled.Person, contentDescription = null)
                            },
                            trailingIcon = {
                                when {
                                    nomeValido -> Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "Nome preenchido",
                                        tint = MaterialTheme.colorScheme.tertiary
                                    )
                                    nome.isNotEmpty() -> IconButton(onClick = { onNomeChange("") }) {
                                        Icon(
                                            imageVector = Icons.Filled.Close,
                                            contentDescription = "Limpar nome"
                                        )
                                    }
                                }
                            },
                            isError = nomeError != null,
                            supportingText = {
                                Text(
                                    text = nomeError ?: "Informe o nome completo como consta no documento"
                                )
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Words,
                                imeAction = ImeAction.Next
                            ),
                            shape = fieldShape,
                            colors = fieldColors,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_nome_completo")
                        )

                        // Campo Endereço Completo
                        if (exibirEndereco) {
                            val endLabel = if (enderecoObrigatorio) {
                                "Endereço completo *"
                            } else {
                                "Endereço completo (opcional)"
                            }
                            OutlinedTextField(
                                value = endereco,
                                onValueChange = onEnderecoChange,
                                label = { Text(endLabel) },
                                placeholder = { Text("Rua, número, complemento, bairro, cidade/UF e CEP") },
                                leadingIcon = {
                                    Icon(Icons.Filled.Home, contentDescription = null)
                                },
                                trailingIcon = if (endereco.trim().length >= 5 && enderecoError == null) {
                                    {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Endereço preenchido",
                                            tint = MaterialTheme.colorScheme.tertiary
                                        )
                                    }
                                } else null,
                                isError = enderecoError != null,
                                supportingText = {
                                    Text(
                                        text = enderecoError ?: "Inclua rua, número, bairro, cidade e ponto de referência"
                                    )
                                },
                                minLines = 2,
                                maxLines = 3,
                                keyboardOptions = KeyboardOptions(
                                    capitalization = KeyboardCapitalization.Words,
                                    imeAction = ImeAction.Next
                                ),
                                shape = fieldShape,
                                colors = fieldColors,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("input_endereco")
                            )
                        }

                        // Campo Telefone / WhatsApp
                        val telLabel = if (telefoneObrigatorio) {
                            "Telefone / WhatsApp *"
                        } else {
                            "Telefone / WhatsApp (opcional)"
                        }
                        OutlinedTextField(
                            value = telefone,
                            onValueChange = onTelefoneChange,
                            label = { Text(telLabel) },
                            placeholder = { Text("Ex: (11) 99999-9999") },
                            leadingIcon = {
                                Icon(Icons.Filled.Phone, contentDescription = null)
                            },
                            trailingIcon = if (telefone.trim().length >= 8 && telefoneError == null) {
                                {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "Telefone preenchido",
                                        tint = MaterialTheme.colorScheme.tertiary
                                    )
                                }
                            } else null,
                            isError = telefoneError != null,
                            supportingText = {
                                Text(
                                    text = telefoneError ?: "DDD + número para contato sobre a triagem e entrega"
                                )
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Phone,
                                imeAction = ImeAction.Next
                            ),
                            shape = fieldShape,
                            colors = fieldColors,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_telefone")
                        )
                    }
                }

                // Campos extras específicos de cada categoria
                extraFieldsContent?.invoke(this)

                // Card opcional de Observações Adicionais
                if (onObservacoesChange != null) {
                    ElevatedCard(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.elevatedCardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = observacoes,
                                onValueChange = {
                                    if (it.length <= 420) onObservacoesChange(it)
                                },
                                label = { Text("Observações adicionais (opcional)") },
                                placeholder = {
                                    Text("Ponto de referência, detalhes clínicos ou recado para a equipe")
                                },
                                leadingIcon = {
                                    Icon(Icons.AutoMirrored.Filled.Notes, contentDescription = null)
                                },
                                supportingText = {
                                    Text("${observacoes.length}/420 caracteres")
                                },
                                minLines = 2,
                                maxLines = 4,
                                shape = fieldShape,
                                colors = fieldColors,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("input_observacoes")
                            )
                        }
                    }
                }

                if (!validationBannerError.isNullOrBlank()) {
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ErrorOutline,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Text(
                                text = validationBannerError,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                }

                // Nota de privacidade LGPD + Botão de Envio
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(horizontal = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = "Suas informações são confidenciais e usadas exclusivamente para triagem social.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Button(
                    onClick = onSubmit,
                    enabled = submitEnabled && !isSubmitting,
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("submit_pedido_button")
                ) {
                    if (isSubmitting) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(22.dp),
                            color = MaterialTheme.colorScheme.onPrimary,
                            strokeWidth = 2.5.dp
                        )
                    } else {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = textoBotaoEnviar,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

/**
 * Sobrecarga autossuficiente da tela genérica de formulário de solicitação com gerenciamento
 * interno de estado para Nome, Endereço, Telefone e Observações, ideal para uso direto ou pré-visualização.
 */
@Composable
fun TelaFormularioSolicitacaoGenerica(
    tituloTela: String,
    onBack: () -> Unit,
    onConfirmarEnvio: (nome: String, endereco: String, telefone: String, observacoes: String) -> Unit,
    modifier: Modifier = Modifier,
    subtituloHeader: String? = "PANC • Formulário de Solicitação"
) {
    var nome by remember { mutableStateOf("") }
    var endereco by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }
    var observacoes by remember { mutableStateOf("") }
    var erroValidacao by remember { mutableStateOf<String?>(null) }

    FormularioSolicitacaoGenerico(
        tituloTela = tituloTela,
        subtituloHeader = subtituloHeader,
        nome = nome,
        onNomeChange = {
            nome = it
            erroValidacao = null
        },
        endereco = endereco,
        onEnderecoChange = {
            endereco = it
            erroValidacao = null
        },
        telefone = telefone,
        onTelefoneChange = {
            telefone = it
            erroValidacao = null
        },
        observacoes = observacoes,
        onObservacoesChange = { observacoes = it },
        validationBannerError = erroValidacao,
        onBack = onBack,
        onSubmit = {
            val nomeTrim = nome.trim()
            val endTrim = endereco.trim()
            val telTrim = telefone.trim()
            erroValidacao = when {
                nomeTrim.length < 3 -> "Informe o nome completo (mínimo 3 caracteres)."
                endTrim.length < 5 -> "Informe o endereço completo."
                telTrim.length < 8 -> "Informe um telefone ou WhatsApp válido."
                else -> null
            }
            if (erroValidacao == null) {
                onConfirmarEnvio(nomeTrim, endTrim, telTrim, observacoes.trim())
            }
        },
        modifier = modifier
    )
}
