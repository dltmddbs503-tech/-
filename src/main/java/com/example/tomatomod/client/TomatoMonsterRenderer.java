package com.example.tomatomod.client;

import com.example.tomatomod.TomatoMod;
import com.example.tomatomod.entity.TomatoMonsterEntity;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.util.Identifier;

/** 바닐라 좀비(플레이어 스킨 레이아웃) 모델에 토마토 스킨을 입힘 */
public class TomatoMonsterRenderer
        extends BipedEntityRenderer<TomatoMonsterEntity, BipedEntityModel<TomatoMonsterEntity>> {

    private static final Identifier TEXTURE =
            Identifier.of(TomatoMod.MOD_ID, "textures/entity/tomato_monster.png");

    public TomatoMonsterRenderer(EntityRendererFactory.Context ctx) {
        super(ctx, new BipedEntityModel<>(ctx.getPart(EntityModelLayers.ZOMBIE)), 0.5f);
    }

    @Override
    public Identifier getTexture(TomatoMonsterEntity entity) {
        return TEXTURE;
    }
}
