import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.key
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.*
import java.awt.image.BufferedImage

val TrayIcon = run {
    val img = BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB)
    val g = img.createGraphics()
    g.color = java.awt.Color(103, 80, 164)
    g.fillRoundRect(0, 0, 32, 32, 8, 8)
    g.color = java.awt.Color.WHITE
    g.font = java.awt.Font("SansSerif", java.awt.Font.BOLD, 20)
    val fm = g.fontMetrics
    g.drawString("C", (32 - fm.stringWidth("C")) / 2, (32 + fm.ascent - fm.descent) / 2)
    g.dispose()
    img.toComposeImageBitmap()
}

fun main() = application {
    Tray(
        icon = BitmapPainter(TrayIcon),
        menu = {
            Item("Show Contacts") { /* focus main window */ }
            Item("Quit") { exitApplication() }
        },
    )

    Window(
        onCloseRequest = ::exitApplication,
        title = "Chat",
        state = rememberWindowState(
            position = WindowPosition(20.dp, 40.dp),
            size = DpSize(380.dp, 700.dp),
        ),
    ) {
        MaterialTheme(colorScheme = darkColorScheme()) {
            ContactList(onContactClick = { ChatState.openChat(it) })
        }
    }

    for (contactId in ChatState.openChats.toList()) {
        val contact = ChatState.contacts.first { it.id == contactId }
        val index = ChatState.openChats.indexOf(contactId)

        key(contactId) {
            Window(
                onCloseRequest = { ChatState.closeChat(contactId) },
                title = "Chat — ${contact.name}",
                state = rememberWindowState(
                    position = WindowPosition((420 + index * 100).dp, (40 + index * 60).dp),
                    size = DpSize(600.dp, 700.dp),
                ),
            ) {
                MaterialTheme(colorScheme = darkColorScheme()) {
                    ChatWindowContent(contactId)
                }
            }
        }
    }
}
