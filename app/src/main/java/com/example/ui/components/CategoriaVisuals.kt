package com.example.ui.components

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.AccessibleForward
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Bathtub
import androidx.compose.material.icons.filled.Bed
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Elderly
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.model.CategoriaAjuda
import com.example.model.StatusPedido
import com.example.ui.theme.OnTerracottaContainer
import com.example.ui.theme.OnTerracottaContainerDark
import com.example.ui.theme.TerracottaContainer
import com.example.ui.theme.TerracottaContainerDark
import com.google.firebase.Timestamp
import java.text.SimpleDateFormat
import java.util.Locale

data class CategoriaAccent(
    val icon: ImageVector,
    val containerColor: Color,
    val contentColor: Color,
    val badgeText: String
)

@Composable
fun categoriaAccent(categoria: CategoriaAjuda): CategoriaAccent {
    val isDark = isSystemInDarkTheme()
    val amberContainer = if (isDark) TerracottaContainerDark else TerracottaContainer
    val onAmberContainer = if (isDark) OnTerracottaContainerDark else OnTerracottaContainer

    return when (categoria) {
        CategoriaAjuda.CADEIRA_RODAS -> CategoriaAccent(
            icon = Icons.AutoMirrored.Filled.AccessibleForward,
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            badgeText = "Mobilidade"
        )
        CategoriaAjuda.CADEIRA_HIGIENICA -> CategoriaAccent(
            icon = Icons.Filled.Bathtub,
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            badgeText = "Higiene & Banho"
        )
        CategoriaAjuda.MULETAS -> CategoriaAccent(
            icon = Icons.Filled.AccessibilityNew,
            containerColor = amberContainer,
            contentColor = onAmberContainer,
            badgeText = "Reabilitação"
        )
        CategoriaAjuda.ANDADOR -> CategoriaAccent(
            icon = Icons.Filled.Elderly,
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            badgeText = "Estabilidade"
        )
        CategoriaAjuda.CAMA_HOSPITALAR -> CategoriaAccent(
            icon = Icons.Filled.Bed,
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
            badgeText = "Cuidado Domiciliar"
        )
        CategoriaAjuda.PROTESE_PERNA -> CategoriaAccent(
            icon = Icons.AutoMirrored.Filled.DirectionsWalk,
            containerColor = amberContainer,
            contentColor = onAmberContainer,
            badgeText = "Sob Medida"
        )
        CategoriaAjuda.FRALDAS_GERIATRICAS -> CategoriaAccent(
            icon = Icons.Filled.HealthAndSafety,
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            badgeText = "Uso Contínuo"
        )
        CategoriaAjuda.MEDICACOES -> CategoriaAccent(
            icon = Icons.Filled.Medication,
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
            badgeText = "Com Receita"
        )
    }
}

@Composable
fun StatusBadge(status: StatusPedido, modifier: Modifier = Modifier) {
    val isDark = isSystemInDarkTheme()
    val amberContainer = if (isDark) TerracottaContainerDark else TerracottaContainer
    val onAmberContainer = if (isDark) OnTerracottaContainerDark else OnTerracottaContainer

    val (bg, fg, icon) = when (status) {
        StatusPedido.EM_ANALISE -> Triple(
            amberContainer,
            onAmberContainer,
            Icons.Filled.HourglassTop
        )
        StatusPedido.APROVADO -> Triple(
            MaterialTheme.colorScheme.tertiaryContainer,
            MaterialTheme.colorScheme.onTertiaryContainer,
            Icons.Filled.Verified
        )
        StatusPedido.ENTREGUE -> Triple(
            MaterialTheme.colorScheme.primaryContainer,
            MaterialTheme.colorScheme.onPrimaryContainer,
            Icons.Filled.CheckCircle
        )
        StatusPedido.CANCELADO -> Triple(
            MaterialTheme.colorScheme.surfaceVariant,
            MaterialTheme.colorScheme.onSurfaceVariant,
            Icons.Filled.Cancel
        )
    }

    Surface(
        color = bg,
        contentColor = fg,
        shape = RoundedCornerShape(50),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = status.label,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

fun formatarTimestamp(timestamp: Timestamp?): String {
    val date = (timestamp ?: Timestamp.now()).toDate()
    val formatter = SimpleDateFormat("dd/MM/yyyy 'às' HH:mm", Locale.forLanguageTag("pt-BR"))
    return formatter.format(date)
}
