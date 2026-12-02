package io.github.jason13official.mob_drops_recipes_overworld;

import java.util.function.Consumer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

public class MobDropsRecipesOverworldClientNeoForge {

  public MobDropsRecipesOverworldClientNeoForge(final IEventBus modEventBus) {

    modEventBus.addListener((Consumer<FMLClientSetupEvent>) event -> MobDropsRecipesOverworldClient.init());
  }
}
