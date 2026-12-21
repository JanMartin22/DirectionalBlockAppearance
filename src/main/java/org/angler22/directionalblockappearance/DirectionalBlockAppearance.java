package org.angler22.directionalblockappearance;

import org.angler22.directionalblockappearance.command.AppearanceCommand;
import org.angler22.directionalblockappearance.command.AppearanceTabCompleter;
import org.angler22.directionalblockappearance.config.Messages;
import org.angler22.directionalblockappearance.config.Settings;
import org.angler22.directionalblockappearance.listener.ProtectionListener;
import org.angler22.directionalblockappearance.listener.ViewListener;
import org.angler22.directionalblockappearance.listener.WandListener;
import org.angler22.directionalblockappearance.manager.AppearanceManager;
import org.angler22.directionalblockappearance.manager.SelectionManager;
import org.angler22.directionalblockappearance.manager.UndoManager;
import org.angler22.directionalblockappearance.storage.Storage;
import org.angler22.directionalblockappearance.storage.YamlStorage;
import org.angler22.directionalblockappearance.view.ViewService;
import org.angler22.directionalblockappearance.wand.Wand;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

/**
 * Main class of DirectionalBlockAppearance.
 * <p>
 * Creates all parts of the plugin on startup and connects them:
 * groups and storage, the view service that sends the fake blocks,
 * selection, wand, undo, listeners and the /dba command.
 * It also starts two repeating tasks: the resync safety net and the autosave.
 */
public final class DirectionalBlockAppearance extends JavaPlugin {
    private AppearanceManager manager;
    private Storage storage;
    private ViewService viewService;
    private SelectionManager selectionManager;
    private Wand wand;
    private UndoManager undoManager;
    private Messages messages;
    private Settings settings;

    /**
     * Loads the config and all saved groups, then registers listeners,
     * the command and the repeating tasks (resync and autosave).
     */
    @Override
    public void onEnable() {
        saveDefaultConfig();
        settings = new Settings(this);
        messages = new Messages(this);
        manager = new AppearanceManager();
        storage = new YamlStorage(new File(getDataFolder(), "groups.yml"), getLogger());
        storage.loadAll(manager);
        manager.markSaved();
        viewService = new ViewService(manager, settings);
        selectionManager = new SelectionManager();
        wand = new Wand(this, settings);
        undoManager = new UndoManager(settings);

        getServer().getPluginManager().registerEvents(new ProtectionListener(manager, viewService, this, messages, settings), this);

        long resyncInterval = settings.getResyncInterval();
        Bukkit.getScheduler().runTaskTimer(this, () -> viewService.resyncAll(), resyncInterval, resyncInterval);

        getServer().getPluginManager().registerEvents(new ViewListener(this, viewService, settings), this);

        getServer().getPluginManager().registerEvents(new WandListener(wand, selectionManager, messages), this);

        getCommand("dba").setTabCompleter(new AppearanceTabCompleter(manager));

        long autosaveInterval = settings.getAutosaveInterval();
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            if (manager.hasChanged()) {
                storage.saveAll(manager);
                manager.markSaved();
            }
        }, autosaveInterval, autosaveInterval);


        getCommand("dba").setExecutor(new AppearanceCommand(manager, viewService, selectionManager, wand, undoManager, messages, settings));

        getLogger().info("Enabled");
    }

    /**
     * Shows the real blocks to all players again and saves all groups.
     */
    @Override
    public void onDisable() {
        if (viewService != null) {
            viewService.restoreAll();
        }
        if (storage != null && manager != null) {
            storage.saveAll(manager);
        }
    }
}