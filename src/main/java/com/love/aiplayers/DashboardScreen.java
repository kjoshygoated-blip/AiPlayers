
package com.love.aiplayers;
import net.minecraft.client.gui.screen.Screen; import net.minecraft.client.gui.widget.*; import net.minecraft.text.Text;
public class DashboardScreen extends Screen {
  private TextFieldWidget apiField, nameField, skinField;
  public DashboardScreen(){ super(Text.literal("AI Players - Create Your AI Friend")); }
  @Override protected void init() {
    int cx=this.width/2-150;
    this.addDrawableChild(new TextWidget(cx,20,300,20,Text.literal("CREATE YOUR AI FRIEND - Press K anytime"), this.textRenderer));
    this.addDrawableChild(new TextWidget(cx,50,300,20,Text.literal("1. API Key - aistudio.google.com/apikey"), this.textRenderer));
    apiField=new TextFieldWidget(this.textRenderer,cx,70,300,20,Text.literal("API Key")); apiField.setText(AIPlayersMod.config.apiKey); this.addDrawableChild(apiField);
    this.addDrawableChild(new TextWidget(cx,100,300,20,Text.literal("2. Name - You will say this name in chat!"), this.textRenderer));
    nameField=new TextFieldWidget(this.textRenderer,cx,120,300,20,Text.literal("Name")); nameField.setText(AIPlayersMod.config.aiName); this.addDrawableChild(nameField);
    this.addDrawableChild(new TextWidget(cx,150,300,20,Text.literal("3. Skin - Username OR C:/.../myskin.png"), this.textRenderer));
    skinField=new TextFieldWidget(this.textRenderer,cx,170,300,20,Text.literal("Skin")); skinField.setText(AIPlayersMod.config.skinUsername); this.addDrawableChild(skinField);
    this.addDrawableChild(new TextWidget(cx,195,300,20,Text.literal("Then in chat just say: Buddy build a house"), this.textRenderer));
    this.addDrawableChild(ButtonWidget.builder(Text.literal("GENERATE AI PLAYER!"), b->{ AIPlayersMod.config.apiKey=apiField.getText().trim(); AIPlayersMod.config.aiName=nameField.getText().trim().isEmpty()?"Buddy":nameField.getText().trim(); String s=skinField.getText().trim(); if(s.endsWith(".png")){AIPlayersMod.config.skinMode="import"; AIPlayersMod.config.skinFilePath=s;} else {AIPlayersMod.config.skinMode="username"; AIPlayersMod.config.skinUsername=s;} AIPlayersMod.config.save(); if(this.client.player!=null) this.client.player.sendMessage(Text.literal("AI Player "+AIPlayersMod.config.aiName+" ready! Say: "+AIPlayersMod.config.aiName+" + what to do!"), false); this.close(); }).dimensions(cx,225,300,30).build());
    this.addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b->this.close()).dimensions(cx,265,300,20).build());
  }
  @Override public boolean shouldPause(){ return false; }
}
