package com.galleta.knocker.client;

import com.galleta.knocker.KnockerMod;
import com.galleta.knocker.entity.KnockerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class KnockerRenderer extends MobRenderer<KnockerEntity, KnockerModel> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(KnockerMod.MODID, "textures/entity/knocker.png");
    public KnockerRenderer(EntityRendererProvider.Context context) {
        super(context, new KnockerModel(context.bakeLayer(KnockerModel.LAYER)), 0.45F);
    }
    @Override public ResourceLocation getTextureLocation(KnockerEntity entity) { return TEXTURE; }
}
