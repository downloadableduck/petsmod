package com.jeff.pets.mob.vanilla.hostile;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class ClientFrostbite extends ClientZombie{
    public ClientFrostbite(EntityType<? extends @NotNull TamableAnimal> entityType, Level level) {
        super(entityType, level);
    }
}
