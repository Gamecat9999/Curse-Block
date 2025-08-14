package com.curseblock;

import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatListener implements Listener {
    private final BlockedWordsManager manager;

    public ChatListener(BlockedWordsManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        String msg = event.getMessage();
        if (manager.isBlocked(msg)) {
            event.setCancelled(true);
            event.getPlayer().sendMessage("§cYour message contains blocked words.");
            System.out.println("[CurseBlock] Blocked message from " + event.getPlayer().getName() + ": " + msg);
        }
    }
}