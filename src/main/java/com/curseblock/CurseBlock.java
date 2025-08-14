package com.curseblock;

import org.bukkit.plugin.java.JavaPlugin;

public class CurseBlock extends JavaPlugin {
    private BlockedWordsManager manager;

    @Override
    public void onEnable() {
        manager = new BlockedWordsManager();
        getServer().getPluginManager().registerEvents(new ChatListener(manager), this);

        getCommand("blockword").setExecutor((sender, command, label, args) -> {
            if (args.length == 0) return false;
            manager.addWord(args[0]);
            sender.sendMessage("§aBlocked word added: " + args[0]);
            return true;
        });

        getCommand("unblockword").setExecutor((sender, command, label, args) -> {
            if (args.length == 0) return false;
            manager.removeWord(args[0]);
            sender.sendMessage("§eBlocked word removed: " + args[0]);
            return true;
        });

        getLogger().info("CurseBlock enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("CurseBlock disabled.");
    }
}