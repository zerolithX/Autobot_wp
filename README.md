<div align="center">

# 🌙 Sleep Reply

**An Android auto-reply assistant for your sleep and offline hours.**

*Sleep when you want. Stay reachable when it matters.*

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](#)
[![AI](https://img.shields.io/badge/AI-OpenRouter-blueviolet.svg)](https://openrouter.ai/)
[![Languages](https://img.shields.io/badge/Languages-English%20%7C%20%E0%A6%AC%E0%A6%BE%E0%A6%82%E0%A6%B2%E0%A6%BE%20%7C%20Banglish-orange.svg)](#features)

</div>

> ⚠️ **Project status:** This repository currently contains the project
> documentation and design. The Android source code is **not in this
> repository yet** — it will be published here soon. Everything below
> describes the app as designed/built locally; there is nothing to
> clone-and-build from this repo until the source lands.

Sleep Reply automatically handles incoming messages while you are sleeping,
unavailable, or busy. It can use [OpenRouter](https://openrouter.ai/) to
generate short, context-aware responses that match the language and tone of
the incoming message — **English, বাংলা, and Banglish**.

## Why Sleep Reply?

Most auto-reply apps send the same fixed message to everyone. Sleep Reply
takes a different approach:

- If a message can be answered safely with the information available, the
  AI replies naturally.
- If it needs your personal knowledge, decision, or action, the AI tells
  the sender you're unavailable and will respond when you're back.
- Replies stay short and conversational — **1–2 sentences**.

The goal is not to replace you. It's to handle the simple conversations
while you're unavailable and leave personal matters for you.

## Features

| Feature | Description |
|---|---|
| 🤖 **AI-powered replies** | Contextual replies via OpenRouter instead of one fixed message |
| 🌙 **Sleep schedule** | Auto-reply only inside a time window you set (e.g. `23:00`–`07:00`) |
| 🔀 **Two reply modes** | **Custom Message** (same predefined text) or **AI Reply** (model-generated) |
| 🗣️ **Multilingual** | Matches English, বাংলা, Banglish, mixed Bangla-English, casual or formal |
| 🎛️ **Custom AI instructions** | Control length, tone, language matching, when to answer vs. defer, personal-info safeguards |
| 🧪 **Reply testing** | Built-in test to verify model + instructions before going live |
| 🔌 **Model selection** | Swap OpenRouter models without changing app behaviour |

### Example

```text
Incoming:  Bhai ghumaccho naki?
Reply:     Haan bhai, ghumacchi 😴 uthle reply dibo.
```

## How it works

```text
Incoming message
      │
      ▼
Auto-reply enabled? ──No──▶ Ignore
      │ Yes
      ▼
Inside schedule? ─────No──▶ Ignore
      │ Yes
      ▼
Reply mode ──▶ Custom message ──────────────┐
      │                                      ▼
      └──▶ AI reply ──▶ OpenRouter ──▶ Send reply
```

## AI behaviour principles

1. **Answer when possible** — if the model has enough information to answer
   safely, it answers directly.
2. **Don't invent personal information** — no made-up plans, appointments,
   commitments, personal facts, or decisions.
3. **Know when to defer** — if only you can provide what's needed, it says
   you're unavailable and will respond later.
4. **Keep it natural** — 1–2 sentences, matching the sender's language and
   style.

## Example conversations

| Incoming | AI reply |
|---|---|
| Are you awake? | I'm sleeping right now 😴 I'll reply when I'm up. |
| Bhai ekta help lagbe, free hoile knock dio. | Ghumacchi bhai 😴 uthle help korbo. |
| ভাই তুমি কোথায়? একটু কথা ছিল। | ঘুমাচ্ছি ভাই 😴 উঠলে কথা বলব। |
| Bhai kalke meeting ase, tumi ashba? | Ghumacchi ekhon 😴 uthle confirm kore dibo. |

> The last type of commitment is only made if the information is actually
> available — otherwise the reply defers to you.

## Configuration

In the app you configure:

- **Reply mode** — `Custom message` or `AI reply (OpenRouter)`
- **OpenRouter API key** — your own key, entered in the app
- **Model** — any OpenRouter model ID, e.g. `qwen/qwen3.8-27b:free`
- **AI instructions** — how the assistant should behave
- **Schedule** — start and end times for automatic replies

### OpenRouter notes

Sleep Reply uses OpenRouter as a common gateway to many models. Example
free model IDs (verify current availability on OpenRouter — IDs, pricing,
and rate limits change):

```text
qwen/qwen3.8-27b:free
inclusionai/ling-3.0-flash-vl:free
google/gemma-4-31b-it:free
```

Free does not mean unlimited — free endpoints can be rate-limited or
temporarily unavailable.

## Security

Your OpenRouter API key is sensitive. **Never:**

- Commit an API key to GitHub
- Put a personal key in source-controlled configuration
- Share screenshots containing the full key
- Publish keys in issues or pull requests

If a key is exposed, revoke it and generate a replacement. For production,
consider a backend proxy so a long-lived private key is never distributed
to clients.

## Privacy

When AI replies are enabled, message content is sent to the selected AI
provider. Before using Sleep Reply with private conversations, understand
which messages are processed, which provider receives them, and that
provider's data-retention and privacy policies. Don't send sensitive
information to an AI model unless you're comfortable with those policies.

## Limitations

- AI quality depends on the selected model; replies are probabilistic and
  can misunderstand slang or Banglish, or answer incorrectly.
- Free AI endpoints may be rate-limited; model availability can change.
- Android background restrictions vary by device and OS version.
- Messaging-platform behaviour can change independently of the app.
- Automatic replies are **not** a substitute for human judgment in
  sensitive conversations.

## Recommended testing

Before enabling auto-reply, test: simple questions (*"What is GDP?"*),
language matching (English / বাংলা / Banglish / mixed), and personal
requests (*"Can you send me your CV?"*, *"What's your plan tomorrow?"*) —
the model should answer the simple ones and defer the personal ones.

## Roadmap

- [ ] Publish Android source code in this repository
- [ ] Multiple AI-provider fallback
- [ ] Automatic model fallback when a provider is unavailable
- [ ] Per-contact rules
- [ ] Reply cooldowns and duplicate-message protection
- [ ] Conversation-aware replies
- [ ] Better Bangla/Banglish evaluation
- [ ] Local/offline model support
- [ ] Reply history and diagnostics
- [ ] More advanced schedules and notification controls

## Development

> Source code coming soon — see [Project status](#-sleep-reply) above.
> Once published:

```bash
git clone https://github.com/zerolithX/Autobot_wp.git
cd Autobot_wp
```

Then open the project in Android Studio, let Gradle sync, build, install on
a device, and configure your OpenRouter key and model in the app.

## Contributing

Contributions are welcome. Check existing issues first, reproduce the
problem, and open an issue with clear steps and relevant logs/screenshots —
**never include API keys or private message content.** For larger changes,
open an issue first to discuss the approach.

## License

[MIT](LICENSE) © 2026 Zerolith

## Disclaimer

Sleep Reply is an automation tool; AI-generated messages may contain errors
or misunderstandings. You are responsible for configuring the app, choosing
an appropriate model, protecting your API credentials, and reviewing the
suitability of automated replies for your conversations.

<div align="center">

**🌙 Sleep. Sleep Reply handles the simple stuff.**

</div>
