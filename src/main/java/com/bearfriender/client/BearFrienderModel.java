package com.bearfriender.client;

import com.bearfriender.BearFrienderMod;
import com.bearfriender.entity.BearFrienderEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class BearFrienderModel extends GeoModel<BearFrienderEntity> {
    private static final ResourceLocation MODEL =
            new ResourceLocation(BearFrienderMod.MOD_ID, "geo/entity/bearfriender.geo.json");
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(BearFrienderMod.MOD_ID, "textures/entity/bearfriender.png");
    private static final ResourceLocation ANIMATION =
            new ResourceLocation(BearFrienderMod.MOD_ID, "animations/entity/bearfriender.animation.json");

    @Override
    public ResourceLocation getModelResource(BearFrienderEntity animatable) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(BearFrienderEntity animatable) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(BearFrienderEntity animatable) {
        return ANIMATION;
    }

    /** Faz a cabeça acompanhar para onde a entidade está olhando (somado à animação). */
    @Override
    public void setCustomAnimations(BearFrienderEntity animatable, long instanceId, AnimationState<BearFrienderEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        CoreGeoBone head = getAnimationProcessor().getBone("head");
        EntityModelData data = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
        if (head != null && data != null) {
            head.setRotX(head.getRotX() + data.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(head.getRotY() + data.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }
}
