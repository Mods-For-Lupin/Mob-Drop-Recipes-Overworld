package io.github.jason13official.mob_drops_recipes_overworld;

import java.util.function.Consumer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class MobDropsRecipesOverworldClientForge {

  public MobDropsRecipesOverworldClientForge(final IEventBus modEventBus) {

    modEventBus.addListener((Consumer<FMLClientSetupEvent>) event -> MobDropsRecipesOverworldClient.init());
  }
}
