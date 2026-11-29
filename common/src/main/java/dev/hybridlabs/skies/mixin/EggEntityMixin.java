package dev.hybridlabs.skies.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.hybridlabs.skies.item.CustomEggItem;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.Objects;

@Mixin(ThrownEgg.class)
public abstract class EggEntityMixin extends ThrowableItemProjectile {
    private EggEntityMixin(EntityType<? extends ThrowableItemProjectile> type, Level world) {
        super(type, world);
    }

    @WrapMethod(method = "onHit")
    private void onHit(HitResult result, Operation<Void> original) {
        Level world = this.level();
        if (!world.isClientSide()) {
            if (this.random.nextInt(8) == 0) {
                int i = 1;
                if (this.random.nextInt(32) == 0) {
                    i = 4;
                }

                for (int j = 0; j < i; ++j) {
                    EntityType<?> childType = getTypeForChild();
                    Entity childEntity = childType.create(world, EntitySpawnReason.TRIGGERED);
                    if (childEntity instanceof AgeableMob passiveChildEntity) {
                        passiveChildEntity.setAge(-24000);
                        // Hatched mod birds are player-owned, so they must not be culled by the distance-despawn check.
                        if (this.getItem().getItem() instanceof CustomEggItem) {
                            passiveChildEntity.setPersistenceRequired();
                        }
                    }
                    if (childEntity != null) {
                        childEntity.snapTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
                        world.addFreshEntity(childEntity);
                    }
                }
            }

            world.broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }

    @Unique
    private EntityType<?> getTypeForChild() {
        ItemStack stack = this.getItem();
        if (stack.getItem() instanceof CustomEggItem eggItem) {
            return (EntityType<?>) Objects.requireNonNull(eggItem.getType()).get();
        }
        return Objects.requireNonNull(EntityTypes.CHICKEN);
    }
}