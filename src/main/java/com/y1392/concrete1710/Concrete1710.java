package com.y1392.concrete1710;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;

@Mod(modid = Concrete1710.MODID, version = Concrete1710.VERSION)
public class Concrete1710
{
    public static final String MODID = "concrete1710";
    public static final String VERSION = "1";
    public static final Block concrete = new ConcreteBlock();
    
    @EventHandler
    public void init(FMLInitializationEvent event) {
        GameRegistry.registerBlock(concrete, ConcreteItem.class, "concrete");
    }
}
