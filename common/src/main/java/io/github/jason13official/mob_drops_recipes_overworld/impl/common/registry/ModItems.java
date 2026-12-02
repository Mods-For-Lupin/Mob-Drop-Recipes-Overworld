package io.github.jason13official.mob_drops_recipes_overworld.impl.common.registry;

import io.github.jason13official.mob_drops_recipes_overworld.MobDropsRecipesOverworld;
import java.util.function.BiConsumer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Rarity;

public class ModItems {

  public static Item OVERWORLD_ESSENCE_COMMON;
  public static Item OVERWORLD_ESSENCE_UNCOMMON;
  public static Item OVERWORLD_ESSENCE_RARE;
  public static Item OVERWORLD_ESSENCE_EPIC;

  public static void register(BiConsumer<Item, ResourceLocation> consumer) {

    OVERWORLD_ESSENCE_COMMON = new Item(new Properties().stacksTo(16).rarity(Rarity.COMMON));
    OVERWORLD_ESSENCE_UNCOMMON = new Item(new Properties().stacksTo(8).rarity(Rarity.UNCOMMON));
    OVERWORLD_ESSENCE_RARE = new Item(new Properties().stacksTo(4).rarity(Rarity.RARE));
    OVERWORLD_ESSENCE_EPIC = new Item(new Properties().stacksTo(1).rarity(Rarity.EPIC));

    consumer.accept(OVERWORLD_ESSENCE_COMMON, MobDropsRecipesOverworld.identifier("overworld_essence_common"));
    consumer.accept(OVERWORLD_ESSENCE_UNCOMMON, MobDropsRecipesOverworld.identifier("overworld_essence_uncommon"));
    consumer.accept(OVERWORLD_ESSENCE_RARE, MobDropsRecipesOverworld.identifier("overworld_essence_rare"));
    consumer.accept(OVERWORLD_ESSENCE_EPIC, MobDropsRecipesOverworld.identifier("overworld_essence_epic"));
  }
}
