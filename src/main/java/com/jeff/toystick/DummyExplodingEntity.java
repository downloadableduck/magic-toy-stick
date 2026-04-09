package com.jeff.toystick;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class DummyExplodingEntity extends LivingEntity {
    static Vec3 vec3 = new Vec3(0, 0, 0);
    final Level level;
    float x = (float) this.getX();
    float y= (float) this.getY();
    float z = (float) this.getZ();

    public DummyExplodingEntity(EntityType<? extends @NotNull LivingEntity> type, Level level) {
        super(type, level);
        this.level = level;
        this.setNoGravity(true);
    }

    @Override
    public void tick() {
        super.tick();
        this.createParticles();
        this.setDeltaMovement(vec3);
        if (this.horizontalCollision || this.verticalCollision) {
            if (this.level instanceof ServerLevel serverLevel) {
                serverLevel.explode(
                        this,
                        null,
                        new ExplosionDamageCalculator() {
                            @Override
                            public float getEntityDamageAmount(Explosion explosion, Entity entity, float f) {
                                return 0;
                            }
                        },
                        this.getX(), this.getY(), this.getZ(),
                        15.0f,
                        false,
                        Level.ExplosionInteraction.BLOCK
                );
                this.discard();
            }
        }
    }

    @Override
    public @NotNull HumanoidArm getMainArm() {
        return HumanoidArm.LEFT;
    }

    public void createParticles() {
        if (level instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.CLOUD,
                        this.getX(), this.getY(), this.getZ(),
                        10, 0.1, 0.1, 0.1, 0.05);
        }
    }
}
