package io.github.jason13official.mob_drops_recipes_overworld;

import net.fabricmc.api.ClientModInitializer;

public class MobDropsRecipesOverworldClientFabric implements ClientModInitializer {

  @Override
  public void onInitializeClient() {

    MobDropsRecipesOverworldClient.init();
  }
}
