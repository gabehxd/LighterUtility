package me.gabehxd.lighterutility;

import lombok.Getter;
import me.gabehxd.lighterutility.anvil.AnvilLimit;
import me.gabehxd.lighterutility.enderman.EndermanNoSwiping;
import me.gabehxd.lighterutility.trample.TrampleListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class LighterUtility extends JavaPlugin {
    @Getter
    private static LighterUtility Instance;

    @Override
    public void onLoad() {
        Instance = this;
    }

    @Override
    public void onEnable() {
        boolean enabled = false;
        if (Config.shouldNotTrample())
        {
            enabled = true;
            getServer().getPluginManager().registerEvents(new TrampleListener(), this);
        }
        if (Config.getNewAnvilLevel() > -1)
        {
            enabled = true;
            getServer().getPluginManager().registerEvents(new AnvilLimit(), this);
        }
        if (Config.preventEndermanGrief())
        {
            enabled = true;
            getServer().getPluginManager().registerEvents(new EndermanNoSwiping(), this);
        }

        if (!enabled)
        {
            getLogger().info("No changes have been set, disabling!");
            getServer().getPluginManager().disablePlugin(this);
        }
    }

    public static class Config {
        public static boolean shouldNotTrample() {
            return LighterUtility.getInstance().getConfig().getBoolean("preventTrample", true);
        }

        public static int getNewAnvilLevel() {
            return LighterUtility.getInstance().getConfig().getInt("maxRepairCost", 60);
        }

        public static boolean preventEndermanGrief() {
            return LighterUtility.getInstance().getConfig().getBoolean("preventEndermanGrief", true);
        }
    }
}
