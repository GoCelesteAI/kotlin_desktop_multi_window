import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun ContactList(onContactClick: (String) -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Text(
            "Chats",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp),
        )
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(ChatState.contacts) { contact ->
                ContactRow(
                    contact = contact,
                    lastMessage = ChatState.lastMessage(contact.id),
                    onClick = { onContactClick(contact.id) },
                )
            }
        }
    }
}

@Composable
fun ContactRow(contact: Contact, lastMessage: String?, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp).clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier.size(48.dp).clip(CircleShape).background(contact.avatarColor),
                contentAlignment = Alignment.Center,
            ) {
                Text(contact.name.first().toString(), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
            Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                Text(contact.name, fontWeight = FontWeight.SemiBold)
                if (lastMessage != null) {
                    Text(lastMessage, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            val statusColor = when (contact.status) {
                "Online" -> androidx.compose.ui.graphics.Color(0xFF4CAF50)
                "Away" -> androidx.compose.ui.graphics.Color(0xFFFFC107)
                else -> androidx.compose.ui.graphics.Color(0xFF9E9E9E)
            }
            Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(statusColor))
        }
    }
}
