package ru.goingplaces.backroomsplugin;

import org.bukkit.generator.ChunkGenerator;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BackroomsPlugin extends JavaPlugin {
    public BackroomsLevelGenerator levelZeroGenerator = new LevelZeroGenerator();
    public BackroomsLevelGenerator levelOneGenerator = new LevelOneGenerator();
    @Override
    public ChunkGenerator getDefaultWorldGenerator(@NotNull String worldName, @Nullable String id)
    {
        if (worldName == "0"){
            return levelZeroGenerator;
        }
        if (worldName == "1"){
            return levelOneGenerator;
        }
        return levelZeroGenerator;
    }

}
