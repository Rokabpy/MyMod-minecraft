package net.mcreator.secondl.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;

import net.mcreator.secondl.procedures.TestRightclickedProcedure;
import mod.chloeprime.aaaparticles.api.common.ParticleEmitterInfo;
import net.minecraft.resources.ResourceLocation;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import org.checkerframework.checker.signature.qual.Identifier;

public class TestItem extends Item {
	public TestItem() {
		super(new Item.Properties());
	}

	private static final ParticleEmitterInfo LIGHT = new ParticleEmitterInfo(ResourceLocation.fromNamespaceAndPath("secondl", "light"));

	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
		InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);
		TestRightclickedProcedure.execute();
		AAALevel.addParticle(world, LIGHT.clone().position(entity.getX(), entity.getY()+2, entity.getZ()));
		return ar;
	}
}














