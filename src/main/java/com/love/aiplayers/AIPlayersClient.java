
package com.love.aiplayers;
import net.fabricmc.api.ClientModInitializer; import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents; import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper; import net.minecraft.client.option.KeyBinding; import net.minecraft.client.util.InputUtil; import org.lwjgl.glfw.GLFW;
public class AIPlayersClient implements ClientModInitializer {
  public static KeyBinding DASHBOARD_KEY;
  @Override public void onInitializeClient() {
    DASHBOARD_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.ai-players.dashboard", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K, "category.ai-players"));
    ClientTickEvents.END_CLIENT_TICK.register(client -> {
      if (client.world != null && !AIPlayersMod.config.dashboardShownForThisWorld) { AIPlayersMod.config.dashboardShownForThisWorld=true; AIPlayersMod.config.save(); client.setScreen(new DashboardScreen()); }
      while (DASHBOARD_KEY.wasPressed()) { client.setScreen(new DashboardScreen()); }
    });
  }
}
