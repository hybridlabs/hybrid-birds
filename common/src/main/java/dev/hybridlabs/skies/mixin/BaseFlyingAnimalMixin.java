package dev.hybridlabs.skies.mixin;

import dev.hybridlabs.hapi.entity.base.skies.BaseFlyingAnimal;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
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
            EntitySpawnReason spawnReason,
            SpawnGroupData entityData,
            CallbackInfoReturnable<SpawnGroupData> cir
    ) {
        if (spawnReason == EntitySpawnReason.SPAWN_ITEM_USE) {
            ((Mob) (Object) this).setPersistenceRequired();
        }
    }
}
