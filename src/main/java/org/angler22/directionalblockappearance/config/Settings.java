package org.angler22.directionalblockappearance.config;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;

/**
 * Holds all config values except the messages (see {@link Messages}).
 * <p>
 * Every value has a default, so old config files without newer keys keep working.
 * Other classes keep this object and ask for a value when they need it,
 * instead of storing it. So they see the new values after {@link #load()}.
 */
public class Settings {
    private final Plugin plugin;

    private double viewDistance;
    private long resyncInterval;
    private long teleportDelay;
    private int selectionRange;
    private int maxBlocks;
    private int maxUndoSteps;
    private long autosaveInterval;
    private Material wandMaterial;
    private boolean protectBreak;
    private boolean protectPlace;
    private boolean protectPistons;
    private boolean protectExplosions;
    private boolean protectEntities;
    private boolean protectFire;
    private boolean protectLiquids;
    private boolean protectNature;

    /**
     * Creates the settings and loads all values from the config.
     *
     * @param plugin the plugin whose config is read
     */
    public Settings(Plugin plugin) {
        this.plugin = plugin;
        load();
    }

    /**
     * Reads all values from the current config of the plugin.
     * Does not read the file again, that is done by {@link Plugin#reloadConfig()}.
     */
    public void load() {
        FileConfiguration config = plugin.getConfig();
        viewDistance = config.getDouble("view.distance", 48);
        resyncInterval = config.getLong("view.resync-interval", 40);
        teleportDelay = config.getLong("view.teleport-delay", 10);
        selectionRange = config.getInt("selection.range", 25);
        maxBlocks = config.getInt("selection.max-blocks", 10000);
        maxUndoSteps = config.getInt("undo.max-steps", 15);
        autosaveInterval = config.getLong("storage.autosave-interval", 600);
        wandMaterial = readWandMaterial(config);
        protectBreak = config.getBoolean("protection.break", true);
        protectPlace = config.getBoolean("protection.place", true);
        protectPistons = config.getBoolean("protection.pistons", true);
        protectExplosions = config.getBoolean("protection.explosions", true);
        protectEntities = config.getBoolean("protection.entities", true);
        protectFire = config.getBoolean("protection.fire", true);
        protectLiquids = config.getBoolean("protection.liquids", true);
        protectNature = config.getBoolean("protection.nature", true);
    }

    /**
     * Reads the wand item from the config (wand.item).
     * Falls back to a golden axe if the configured item is missing or invalid.
     *
     * @param config the config to read from
     * @return the material of the wand, never null
     */
    private Material readWandMaterial(FileConfiguration config) {
        Material material = Material.matchMaterial(config.getString("wand.item", "GOLDEN_AXE"));
        if (material != null && material.isItem() && !material.isAir()) {
            return material;
        }
        return Material.GOLDEN_AXE;
    }

    /**
     * Returns the radius around a player in which fake blocks are shown (view.distance).
     *
     * @return the radius in blocks
     */
    public double getViewDistance() {
        return viewDistance;
    }

    /**
     * Returns the time between two safety resyncs (view.resync-interval).
     *
     * @return the interval in ticks
     */
    public long getResyncInterval() {
        return resyncInterval;
    }

    /**
     * Returns the delay before the resync after a teleport, respawn or world change (view.teleport-delay).
     *
     * @return the delay in ticks
     */
    public long getTeleportDelay() {
        return teleportDelay;
    }

    /**
     * Returns the maximum distance for pos1, pos2 and quickset (selection.range).
     *
     * @return the distance in blocks
     */
    public int getSelectionRange() {
        return selectionRange;
    }

    /**
     * Returns the maximum selection size for set and clear (selection.max-blocks).
     *
     * @return the maximum number of blocks
     */
    public int getMaxBlocks() {
        return maxBlocks;
    }

    /**
     * Returns the maximum number of undo steps kept per player (undo.max-steps).
     *
     * @return the maximum number of steps
     */
    public int getMaxUndoSteps() {
        return maxUndoSteps;
    }

    /**
     * Returns the time between two autosaves (storage.autosave-interval).
     *
     * @return the interval in ticks
     */
    public long getAutosaveInterval() {
        return autosaveInterval;
    }

    /**
     * Returns the material of the selection wand (wand.item).
     *
     * @return the material, a golden axe if the configured item is invalid
     */
    public Material getWandMaterial() {
        return wandMaterial;
    }

    /**
     * Checks if DBA blocks are protected against breaking blocks (protection.break).
     *
     * @return true if protected
     */
    public boolean isProtectBreak() {
        return protectBreak;
    }

    /**
     * Checks if DBA blocks are protected against placing blocks and using buckets (protection.place).
     *
     * @return true if protected
     */
    public boolean isProtectPlace() {
        return protectPlace;
    }

    /**
     * Checks if DBA blocks are protected against pistons (protection.pistons).
     *
     * @return true if protected
     */
    public boolean isProtectPistons() {
        return protectPistons;
    }

    /**
     * Checks if DBA blocks are protected against explosions (protection.explosions).
     *
     * @return true if protected
     */
    public boolean isProtectExplosions() {
        return protectExplosions;
    }

    /**
     * Checks if DBA blocks are protected against changes by entities (protection.entities).
     *
     * @return true if protected
     */
    public boolean isProtectEntities() {
        return protectEntities;
    }

    /**
     * Checks if DBA blocks are protected against burning (protection.fire).
     *
     * @return true if protected
     */
    public boolean isProtectFire() {
        return protectFire;
    }

    /**
     * Checks if DBA blocks are protected against liquids and sponges (protection.liquids).
     *
     * @return true if protected
     */
    public boolean isProtectLiquids() {
        return protectLiquids;
    }

    /**
     * Checks if DBA blocks are protected against natural changes like decay, melting and growth (protection.nature).
     *
     * @return true if protected
     */
    public boolean isProtectNature() {
        return protectNature;
    }
}
