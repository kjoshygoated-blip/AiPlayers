
package com.love.aiplayers;
import com.google.gson.Gson; import java.nio.file.*;
public class AIConfig {
  public String apiKey = "";
  public String aiName = "Buddy";
  public String skinMode = "username"; public String skinUsername = "Steve"; public String skinFilePath = "";
  public boolean dashboardShownForThisWorld = false;
  public static AIConfig load(){ try{ Path p=Path.of("config/ai-players.json"); if(Files.exists(p)) return new Gson().fromJson(Files.readString(p), AIConfig.class); }catch(Exception e){} return new AIConfig(); }
  public void save(){ try{ Path p=Path.of("config/ai-players.json"); Files.createDirectories(p.getParent()); Files.writeString(p, new Gson().toJson(this)); }catch(Exception e){ e.printStackTrace(); } }
}
