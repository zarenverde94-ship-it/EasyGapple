package com.example.easygapple;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapelessRecipe;
import org.bukkit.plugin.java.JavaPlugin;

public class EasyGapple extends JavaPlugin {
    @Override
    public void onEnable() {
        Bukkit.removeRecipe(NamespacedKey.minecraft("golden_apple"));

        ShapelessRecipe recipe = new ShapelessRecipe(
            new NamespacedKey(this, "cheap_gapple"),
            new ItemStack(Material.GOLDEN_APPLE)
        );
        recipe.addIngredient(1, Material.APPLE);
        recipe.addIngredient(1, Material.GOLD_INGOT);

        Bukkit.addRecipe(recipe);
    }
}
