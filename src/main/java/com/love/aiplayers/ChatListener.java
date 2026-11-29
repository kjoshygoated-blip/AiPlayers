
package com.love.aiplayers;
import net.minecraft.server.network.ServerPlayerEntity; import net.minecraft.text.Text;
public class ChatListener {
  // YOU SAY: "Buddy build a house" / "Buddy, follow me" / "Hey Buddy how are you?"
  // NO /ai NEEDED! Just say his NAME!
  public static void onChat(ServerPlayerEntity player, String rawText) {
    if (player == null) return;
    String name = AIPlayersMod.config.aiName; // e.g. Buddy
    String lower = rawText.toLowerCase();
    String nameLower = name.toLowerCase();
    // Does message contain his name? "buddy build a house" OR "hey buddy" OR "buddy"
    if (!lower.contains(nameLower)) return; // Not talking to him - ignore, normal chat
    // Don't let AI reply to itself
    if (player.getName().getString().equalsIgnoreCase(name)) return;
    // Remove name from task: "Buddy build a house" -> "build a house"
    String task = rawText.replaceFirst("(?i)" + java.util.regex.Pattern.quote(name), "").replaceFirst("^[ ,!?.]+", "").trim();
    if (task.isEmpty()) task = "hello";
    // Show in chat that he heard you
    player.sendMessage(Text.literal("<" + name + "> Got it! Thinking..."), false);
    AIBrainV3.ask(player, task);
  }
}
