package io.github.jason13official.mob_drops_recipes_overworld.impl.common.registry;

import io.github.jason13official.monolib.platform.Services;
import io.github.jason13official.mob_drops_recipes_overworld.Constants;
import io.github.jason13official.mob_drops_recipes_overworld.MobDropsRecipesOverworld;
import java.util.function.BiConsumer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModTabs {

  public static CreativeModeTab MOB_DROPS_RECIPES_OVERWORLD;

  public static void register(BiConsumer<CreativeModeTab, ResourceLocation> consumer) {

    MOB_DROPS_RECIPES_OVERWORLD = Services.registry().tabBuilder()
        .icon(() -> new ItemStack(ModItems.OVERWORLD_ESSENCE_COMMON))
        .title(Component.translatable("itemGroup.mobDropsRecipesOverworld"))
        .displayItems((itemDisplayParameters, output) -> {
          output.accept(ModItems.OVERWORLD_ESSENCE_COMMON);
          output.accept(ModItems.OVERWORLD_ESSENCE_UNCOMMON);
          output.accept(ModItems.OVERWORLD_ESSENCE_RARE);
          output.accept(ModItems.OVERWORLD_ESSENCE_EPIC);
        }).build();

    consumer.accept(MOB_DROPS_RECIPES_OVERWORLD, MobDropsRecipesOverworld.identifier(Constants.MOD_ID));
  }
}
