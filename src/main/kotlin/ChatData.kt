import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.graphics.Color

data class Contact(
    val id: String,
    val name: String,
    val avatarColor: Color,
    val status: String,
)

data class Message(
    val contactId: String,
    val text: String,
    val fromMe: Boolean,
    val timestamp: Long = System.currentTimeMillis(),
)

object ChatState {
    val contacts = listOf(
        Contact("alice", "Alice", Color(0xFF6750A4), "Online"),
        Contact("bob", "Bob", Color(0xFF0288D1), "Online"),
        Contact("charlie", "Charlie", Color(0xFF388E3C), "Away"),
        Contact("diana", "Diana", Color(0xFFE64A19), "Offline"),
    )

    val messages = mutableStateMapOf<String, SnapshotStateList<Message>>()
    val openChats = mutableStateListOf<String>()

    init {
        messages["alice"] = mutableStateListOf(
            Message("alice", "Hey! How's your Compose project going?", false),
            Message("alice", "Pretty good! Learning multi-window support.", true),
        )
        messages["bob"] = mutableStateListOf(
            Message("bob", "Did you see the new Kotlin release?", false),
        )
    }

    fun getMessages(contactId: String): SnapshotStateList<Message> {
        return messages.getOrPut(contactId) { mutableStateListOf() }
    }

    fun sendMessage(contactId: String, text: String) {
        getMessages(contactId).add(Message(contactId, text, fromMe = true))
    }

    fun openChat(contactId: String) {
        if (contactId !in openChats) openChats.add(contactId)
    }

    fun closeChat(contactId: String) {
        openChats.remove(contactId)
    }

    fun lastMessage(contactId: String): String? {
        return getMessages(contactId).lastOrNull()?.text
    }

    val cannedResponses = listOf(
        "That sounds great!",
        "I'll look into it.",
        "Interesting, tell me more!",
        "Sure, let me check.",
        "Haha, nice one!",
        "I agree completely.",
        "Let's discuss tomorrow.",
        "Thanks for letting me know!",
    )
}
