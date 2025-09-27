package com.y1392.concrete1710;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

public class ConcreteBlock extends Block {
	IIcon[] icons;
    protected ConcreteBlock() {
        super(Material.rock);
        setHardness(1.8f);
        setResistance(1.8f);
        setBlockName("concrete");
        setCreativeTab(CreativeTabs.tabBlock);
    }
    @Override
    public int damageDropped(int meta) {
    	return meta;
    }
    @Override
    public void getSubBlocks(Item item, CreativeTabs tab, List list) {
    	for (int i = 0; i < 16; i++) {
    		list.add(new ItemStack(item, 1, i));
    	}
    }
    @Override
    public void registerBlockIcons(IIconRegister reg) {
    	icons = new IIcon[16];
    	for (int i = 0; i < 16; i++) {
    		icons[i] = reg.registerIcon("concrete1710:concrete_" + i);
    	}
    }
    @Override
    public IIcon getIcon(int side, int meta) {
    	return icons[meta];
    }
}
