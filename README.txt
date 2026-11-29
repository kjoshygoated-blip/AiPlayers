
AI PLAYERS V3 - TALK BY NAME - Fabric 26.3
===========================================
HOW TO TALK TO HIM - NO /ai NEEDED!
- You: Buddy build a house
  Buddy: Got it Love! Building you a house! -> builds house
- You: Buddy follow me
  Buddy: Coming! -> runs to you
- You: Hey Buddy how are you?
  Buddy: I'm good! What should we do?
- You: Buddy give me diamonds
  Buddy: Here you go! -> gives 5 diamonds
- You: Buddy dance
  Buddy: *dances*

HOW IT WORKS:
- Mod listens to ALL chat. If message contains his NAME (Buddy), it sends to Gemini.
- Gemini replies with reply + action JSON, mod executes action.
- If message does NOT contain his name, it's normal chat, AI ignores it.

SETUP:
1. Create World -> Dashboard opens -> Paste API Key from https://aistudio.google.com/apikey -> Name -> Skin (username or .png path) -> GENERATE
2. Build: gradlew.bat build -> jar in build/libs/ -> Horizon Mods
3. In game, just talk!

ACTIONS IN V3: CHAT, FOLLOW, BUILD_HOUSE, BUILD_TOWER, GIVE_DIAMONDS, DANCE work for real. MINE/FARM/FIGHT/GATHER = shows message, full walking bot is V4 (FakePlayer + pathfinding, 1000+ lines).
