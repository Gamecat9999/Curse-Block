# CurseBlock 🔒

CurseBlock is a lightweight Minecraft plugin that blocks curse words and any custom words defined by server admins. Designed for Spigot servers using Java and Maven.

## Features
- 🚫 Blocks common curse words and their variations (e.g. `f*ck`, `a$$`, etc.)
- 🛡️ Admins can add/remove blocked words via commands
- 📜 Logs blocked messages to console
- ⚙️ Easy to extend with regex or config support

## Commands
- `/blockword <word>` – Add a word to the block list
- `/unblockword <word>` – Remove a word from the block list

## Permissions
- `curseblock.admin` – Required to manage blocked words

## Installation
1. Clone this repo
2. Run `mvn clean package`
3. Drop the `.jar` file into your server's `plugins/` folder
4. Restart your server

## License
MIT
