
package com.love.aiplayers;
import net.minecraft.server.network.ServerPlayerEntity; import net.minecraft.text.Text;
public class AIActionExecutorV3 {
  public static void execute(ServerPlayerEntity player, String action) {
    var server = player.getServer(); var pos = player.getBlockPos();
    String cmdPrefix = "";
    switch(action) {
      case "FOLLOW": case "COME_HERE":
        // In full version: FakePlayer pathfinds to you. V3: show hearts + teleport a marker
        player.sendMessage(Text.literal("[" + AIPlayersMod.config.aiName + " is running to you!]"), false);
        server.getCommandManager().executeWithPrefix(server.getCommandSource(), "/particle minecraft:heart " + pos.getX() + " " + (pos.getY()+2) + " " + pos.getZ() + " 1 1 1 0.1 10");
        break;
      case "BUILD_HOUSE":
        server.getCommandManager().executeWithPrefix(server.getCommandSource(), "/fill " + pos.getX() + " " + pos.getY() + " " + (pos.getZ()+2) + " " + (pos.getX()+5) + " " + (pos.getY()+3) + " " + (pos.getZ()+7) + " minecraft:oak_planks");
        server.getCommandManager().executeWithPrefix(server.getCommandSource(), "/fill " + (pos.getX()+1) + " " + (pos.getY()+1) + " " + (pos.getZ()+3) + " " + (pos.getX()+4) + " " + (pos.getY()+2) + " " + (pos.getZ()+6) + " minecraft:air");
        player.sendMessage(Text.literal("House built next to you!"), false);
        break;
      case "BUILD_TOWER":
        server.getCommandManager().executeWithPrefix(server.getCommandSource(), "/fill " + pos.getX() + " " + pos.getY() + " " + pos.getZ() + " " + pos.getX() + " " + (pos.getY()+10) + " " + pos.getZ() + " minecraft:stone_bricks");
        break;
      case "GIVE_DIAMONDS": server.getCommandManager().executeWithPrefix(server.getCommandSource(), "/give " + player.getName().getString() + " minecraft:diamond 5"); break;
      case "DANCE": server.getCommandManager().executeWithPrefix(server.getCommandSource(), "/effect give " + player.getName().getString() + " minecraft:jump_boost 3 2"); break;
      case "MINE": case "GATHER_WOOD": case "FARM": case "FIGHT":
        player.sendMessage(Text.literal("[" + AIPlayersMod.config.aiName + " is doing " + action + " - Full bot movement comes in V4 with FakePlayer!]"), false);
        break;
      default: break; // CHAT - just reply, no action
    }
  }
}
