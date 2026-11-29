package dev.hybridlabs.skies.mixin;

import dev.hybridlabs.hapi.entity.base.flying.BaseFlyingAnimal;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Birds placed with a spawn egg are player-owned, so they must survive the
 * distance-despawn check the same way bred, hatched and netted birds do.
 */
@Mixin(BaseFlyingAnimal.class)
public abstract class BaseFlyingAnimalMixin {
    @Inject(method = "finalizeSpawn", at = @At("HEAD"))
    private void hybridbirds$keepPlayerSpawnedBirds(
            ServerLevelAccessor world,
            DifficultyInstance difficulty,
            MobSpawnType spawnReason,
            SpawnGroupData entityData,
            CompoundTag persistentData,
            CallbackInfoReturnable<SpawnGroupData> cir
    ) {
        if (spawnReason == MobSpawnType.SPAWN_EGG) {
            ((Mob) (Object) this).setPersistenceRequired();
        }
    }
}
