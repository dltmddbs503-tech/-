package com.example.tomatomod.entity;

import com.example.tomatomod.TomatoMod;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class TomatoProjectileEntity extends ThrownItemEntity {

    public TomatoProjectileEntity(EntityType<? extends TomatoProjectileEntity> type, World world) {
        super(type, world);
    }

    public TomatoProjectileEntity(World world, LivingEntity owner) {
        super(TomatoMod.TOMATO_PROJECTILE, owner, world);
    }

    @Override
    protected Item getDefaultItem() {
        return TomatoMod.TOMATO;
    }

    @Override
    protected void onEntityHit(EntityHitResult hit) {
        super.onEntityHit(hit);
        // 토마토 몬스터끼리는 데미지 없음
        if (hit.getEntity() instanceof TomatoMonsterEntity) return;
        hit.getEntity().damage(this.getDamageSources().thrown(this, this.getOwner()), 2.0f);
    }

    @Override
    protected void onCollision(HitResult hit) {
        super.onCollision(hit);
        if (!this.getWorld().isClient) {
            this.getWorld().sendEntityStatus(this, (byte) 3);
            this.discard();
        }
    }

    @Override
    public void handleStatus(byte status) {
        if (status == 3) {
            // 토마토 터지는 파티클
            for (int i = 0; i < 12; i++) {
                this.getWorld().addParticle(new ItemStackParticleEffect(ParticleTypes.ITEM, this.getStack()),
                        this.getX(), this.getY(), this.getZ(),
                        (this.random.nextDouble() - 0.5) * 0.2,
                        this.random.nextDouble() * 0.2,
                        (this.random.nextDouble() - 0.5) * 0.2);
            }
        }
    }
}
