package io.github.jason13official.mob_drops_recipes_overworld.impl.common.registry;

import io.github.jason13official.mob_drops_recipes_overworld.Constants;
import io.github.jason13official.mob_drops_recipes_overworld.MobDropsRecipesOverworld;
import io.github.jason13official.mob_drops_recipes_overworld.platform.Services;
import java.util.function.BiConsumer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModTabs {

  public static CreativeModeTab OVERWORLD;

  public static void register(BiConsumer<CreativeModeTab, Identifier> consumer) {

    OVERWORLD = Services.PLATFORM.tabBuilder()
        .icon(() -> new ItemStack(ModItems.OVERWORLD_ESSENCE_COMMON))
        .title(Component.translatable("itemGroup.mobDropsRecipesOverworld"))
        .displayItems((itemDisplayParameters, output) -> {
          output.accept(ModItems.OVERWORLD_ESSENCE_COMMON);
          output.accept(ModItems.OVERWORLD_ESSENCE_UNCOMMON);
          output.accept(ModItems.OVERWORLD_ESSENCE_RARE);
          output.accept(ModItems.OVERWORLD_ESSENCE_EPIC);
        }).build();

    consumer.accept(OVERWORLD, MobDropsRecipesOverworld.identifier(Constants.MOD_ID));
  }
}
