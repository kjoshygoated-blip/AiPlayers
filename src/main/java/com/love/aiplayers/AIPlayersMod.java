
package com.love.aiplayers;
import net.fabricmc.api.ModInitializer;
public class AIPlayersMod implements ModInitializer {
  public static AIConfig config = AIConfig.load();
  @Override public void onInitialize() {
    System.out.println("AI Players V3 loaded! Just say his name in chat!");
    // Listen to ALL chat messages - if it starts with AI name, AI answers!
    net.fabricmc.fabric.api.message.v1.ServerMessageEvents.CHAT_MESSAGE.register((msg, sender, type) -> {
      String text = msg.getContent().getString();
      ChatListener.onChat(sender, text);
    });
    net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback.EVENT.register((d,r,e)->{
      d.register(net.minecraft.server.command.CommandManager.literal("ai").then(net.minecraft.server.command.CommandManager.argument("task", com.mojang.brigadier.arguments.StringArgumentType.greedyString()).executes(c->{ ChatListener.onChat(c.getSource().getPlayer(), com.mojang.brigadier.arguments.StringArgumentType.getString(c,"task")); return 1; })));
    });
  }
}
