package ru.goingplaces.backroomsplugin.materialgetters;

import org.bukkit.Material;
import ru.goingplaces.backroomsplugin.modulesystem.MaterialGetter;

public record SingleMaterialGetter(Material material) implements MaterialGetter {
    public Material getMaterial(){
        return this.material;
    }
}
