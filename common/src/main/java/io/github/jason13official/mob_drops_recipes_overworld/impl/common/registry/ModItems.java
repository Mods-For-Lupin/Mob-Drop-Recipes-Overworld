package io.github.jason13official.mob_drops_recipes_overworld.impl.common.registry;

import io.github.jason13official.mob_drops_recipes_overworld.MobDropsRecipesOverworld;
import java.util.function.BiConsumer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {

  public static Item OVERWORLD_ESSENCE_COMMON;
  public static Item OVERWORLD_ESSENCE_UNCOMMON;
  public static Item OVERWORLD_ESSENCE_RARE;
  public static Item OVERWORLD_ESSENCE_EPIC;

  public static void register(BiConsumer<Item, Identifier> consumer) {

    OVERWORLD_ESSENCE_COMMON = register(consumer, "overworld_essence_common", 16, Rarity.COMMON);
    OVERWORLD_ESSENCE_UNCOMMON = register(consumer, "overworld_essence_uncommon", 8, Rarity.UNCOMMON);
    OVERWORLD_ESSENCE_RARE = register(consumer, "overworld_essence_rare", 4, Rarity.RARE);
    OVERWORLD_ESSENCE_EPIC = register(consumer, "overworld_essence_epic", 1, Rarity.EPIC);
  }

  private static Item register(BiConsumer<Item, Identifier> consumer, String name, int stackSize, Rarity rarity) {

    Identifier id = MobDropsRecipesOverworld.identifier(name);
    Item item = new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)).stacksTo(stackSize).rarity(rarity));
    consumer.accept(item, id);
    return item;
  }
}
