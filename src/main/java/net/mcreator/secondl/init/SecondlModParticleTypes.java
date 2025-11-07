/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.secondl.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import net.mcreator.secondl.SecondlMod;

public class SecondlModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, SecondlMod.MODID);
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> TESTPARTICLE = REGISTRY.register("testparticle", () -> new SimpleParticleType(false));
}