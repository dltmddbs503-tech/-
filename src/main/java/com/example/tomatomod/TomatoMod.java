package com.example.tomatomod;

import com.example.tomatomod.entity.TomatoMonsterEntity;
import com.example.tomatomod.entity.TomatoProjectileEntity;
import com.example.tomatomod.item.TomatoItem;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;

public class TomatoMod implements ModInitializer {
    public static final String MOD_ID = "tomatomod";

    public static final Item TOMATO = Registry.register(Registries.ITEM,
            Identifier.of(MOD_ID, "tomato"), new TomatoItem(new Item.Settings().maxCount(16)));

    public static final EntityType<TomatoMonsterEntity> TOMATO_MONSTER = Registry.register(
            Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "tomato_monster"),
            EntityType.Builder.create(TomatoMonsterEntity::new, SpawnGroup.CREATURE)
                    .dimensions(0.6f, 1.95f)
                    .maxTrackingRange(10)
                    .build("tomato_monster"));

    public static final EntityType<TomatoProjectileEntity> TOMATO_PROJECTILE = Registry.register(
            Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "tomato_projectile"),
            EntityType.Builder.<TomatoProjectileEntity>create(TomatoProjectileEntity::new, SpawnGroup.MISC)
                    .dimensions(0.25f, 0.25f)
                    .maxTrackingRange(4)
                    .trackingTickInterval(10)
                    .build("tomato_projectile"));

    public static final Item TOMATO_MONSTER_SPAWN_EGG = Registry.register(Registries.ITEM,
            Identifier.of(MOD_ID, "tomato_monster_spawn_egg"),
            new SpawnEggItem(TOMATO_MONSTER, 0xD6281E, 0x4C9A2A, new Item.Settings()));

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(TOMATO_MONSTER, TomatoMonsterEntity.createAttributes());

        SpawnRestriction.register(TOMATO_MONSTER, SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, TomatoMonsterEntity::canSpawn);

        // 오버월드 모든 바이옴에서 흔하게 스폰 (양: 12, 이 몹: 40)
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.CREATURE, TOMATO_MONSTER, 40, 2, 4);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS)
                .register(entries -> entries.add(TOMATO_MONSTER_SPAWN_EGG));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register(entries -> entries.add(TOMATO));
    }
}
