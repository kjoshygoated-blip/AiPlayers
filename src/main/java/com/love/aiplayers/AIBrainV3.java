
package com.love.aiplayers;
import net.minecraft.server.network.ServerPlayerEntity; import net.minecraft.text.Text;
import java.net.URI; import java.net.http.*; import java.util.concurrent.CompletableFuture;
public class AIBrainV3 {
  public static void ask(ServerPlayerEntity player, String task) {
    String name = AIPlayersMod.config.aiName;
    if (AIPlayersMod.config.apiKey.isEmpty()) { player.sendMessage(Text.literal("<"+name+"> I need API Key! Press K, paste from aistudio.google.com/apikey"), false); return; }
    String prompt = "You are " + name + ", a friendly Minecraft AI friend of Love. Player said: '" + task + "'. " +
      "Reply as JSON ONLY: {\"reply\":\"1 short friendly sentence, talk like a friend\", \"action\":\"CHAT|FOLLOW|BUILD_HOUSE|BUILD_TOWER|MINE|FARM|FIGHT|DANCE|GATHER_WOOD|COME_HERE|GIVE_DIAMONDS\"} " +
      "If player just chats (how are you, hi, thank you), use CHAT. If player asks to do something, pick the matching action.";
    String json = "{\"contents\":[{\"parts\":[{\"text\":\"" + prompt.replace("\"","").replace("\n"," ") + "\"}]}]}";
    CompletableFuture.runAsync(() -> {
      try {
        HttpClient c = HttpClient.newHttpClient();
        HttpRequest r = HttpRequest.newBuilder().uri(URI.create("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=" + AIPlayersMod.config.apiKey)).header("Content-Type","application/json").POST(HttpRequest.BodyPublishers.ofString(json)).build();
        HttpResponse<String> res = c.send(r, HttpResponse.BodyHandlers.ofString());
        String body = res.body();
        // Parse reply + action - simple contains check for V3, full JSON parse in production
        String reply = "Got it! Doing it!";
        if (body.contains("reply")) { try { int s = body.indexOf("reply") + 10; int e = body.indexOf("\"", s); if (s>10 && e>s) reply = body.substring(s, e); } catch(Exception e){} }
        String action = "CHAT";
        for (String a : new String[]{"FOLLOW","BUILD_HOUSE","BUILD_TOWER","MINE","FARM","FIGHT","DANCE","GATHER_WOOD","COME_HERE","GIVE_DIAMONDS"}) if (body.contains(a)) { action = a; break; }
        String finalReply = reply; String finalAction = action;
        player.getServer().execute(() -> {
          player.sendMessage(Text.literal("<" + name + "> " + finalReply), false);
          AIActionExecutorV3.execute(player, finalAction);
        });
      } catch(Exception e){ player.getServer().execute(()-> player.sendMessage(Text.literal("<"+name+"> Oops, API error - check key! " + e.getMessage()), false)); }
    });
  }
}
