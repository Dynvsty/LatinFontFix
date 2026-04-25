package com.dynvsty.latinfontfix;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import java.lang.reflect.Field;

@Mod(modid = LatinFontFix.MODID, version = LatinFontFix.VERSION, acceptedMinecraftVersions = "[1.8.9]")
public class LatinFontFix {
    public static final String MODID = "latinfontfix";
    public static final String VERSION = "1.0.0";

    private Field unicodeFlagField;
    private boolean originalUnicodeFlag = false;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);

        try {
            FontRenderer fr = Minecraft.getMinecraft().fontRendererObj;
            for (Field f : fr.getClass().getDeclaredFields()) {
                if (f.getType() == boolean.class) {
                    f.setAccessible(true);
                    unicodeFlagField = f;
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SubscribeEvent
    public void onRenderTick(TickEvent.RenderTickEvent event) {
        if (unicodeFlagField == null) return;

        try {
            FontRenderer fr = Minecraft.getMinecraft().fontRendererObj;
            originalUnicodeFlag = unicodeFlagField.getBoolean(fr);

            if (event.phase == TickEvent.Phase.START && originalUnicodeFlag) {
                unicodeFlagField.setBoolean(fr, false);
            } else if (event.phase == TickEvent.Phase.END) {
                unicodeFlagField.setBoolean(fr, originalUnicodeFlag);
            }
        } catch (Exception e) {
        }
    }
}
