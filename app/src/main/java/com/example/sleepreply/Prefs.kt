package com.example.sleepreply

object Prefs {
    const val NAME = "sleep_reply"
    const val ENABLED = "enabled"
    const val MESSAGE = "message"
    const val START = "start_minutes"
    const val END = "end_minutes"
    const val USE_WINDOW = "use_window"

    const val MODE = "mode"
    const val MODE_CUSTOM = "custom"
    const val MODE_AI = "ai"

    const val API_KEY = "gemini_key"
    const val MODEL = "gemini_model"
    const val INSTRUCTIONS = "ai_instructions"

    const val DEFAULT_MESSAGE = "I'm sleeping, catch you later."
    const val DEFAULT_MODEL = "gemini-2.5-flash"
    const val DEFAULT_INSTRUCTIONS =
        "You are replying on behalf of the phone's owner, who is currently unavailable (for example sleeping). " +
        "Reply in the same language as the incoming message. Keep it short (1-2 sentences), friendly and natural. " +
        "Do not invent facts or make promises. If the person needs something, say the owner will reply when they are back."
}
