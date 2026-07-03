package com.jeff.toystick;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

import static com.jeff.toystick.Initializer.MOD_ID;

public class ToyStickItem extends Item {
    static Item magicToyStick = register("magic_toy_stick", ToyStickItem::new, new Item.Properties()
            .stacksTo(1));

    public ToyStickItem(Properties properties) {
        super(properties);
    }

    public static <T extends Item> T register(String name, Function<Properties, T> itemFactory, Properties settings) {

        ResourceKey<@NotNull Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name));

        T item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    static void initialize() {
    }

    @Override
    public @NotNull InteractionResult use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        super.use(level, player, hand);
        Vec3 lookDir = player.getLookAngle();
        player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20, 255, false, false, false));


        if (player.getItemInHand(hand).is(magicToyStick)) {
            Vec3 recoil;
            if (player.isJumping()) {
                recoil = new Vec3(-lookDir.x, -lookDir.y * 5, -lookDir.z);
            } else if (player.onGround()) {
                recoil = new Vec3(-lookDir.x, -lookDir.y * 6, -lookDir.z);
            } else {
                recoil = player.getDeltaMovement();
            }

            player.setDeltaMovement(recoil);
            if (level instanceof ServerLevel serverLevel) {
                //serverLevel.explode(player, x, y, z, 7, Level.ExplosionInteraction.BLOCK);
                //serverLevel.explode(player, particlePos.x, particlePos.y, particlePos.z, 50, Level.ExplosionInteraction.BLOCK);
                DummyExplodingEntity dummyExplodingEntity = new DummyExplodingEntity(Initializer.EXPLODING_ENTITY, level);
                DummyExplodingEntity.vec3 = lookDir;
                dummyExplodingEntity.setPos(player.position());
                serverLevel.addFreshEntity(dummyExplodingEntity);
                serverLevel.playSound(null, player.getOnPos(), SoundEvents.FIREWORK_ROCKET_LAUNCH, SoundSource.PLAYERS, 2.0f, 1.0f);
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean isFoil(@NotNull ItemStack itemStack) {
        return true;
    }
}
