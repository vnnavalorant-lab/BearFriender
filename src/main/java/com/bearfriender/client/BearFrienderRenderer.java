package com.bearfriender.client;

import com.bearfriender.entity.BearFrienderEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class BearFrienderRenderer extends GeoEntityRenderer<BearFrienderEntity> {
    public BearFrienderRenderer(EntityRendererProvider.Context context) {
        super(context, new BearFrienderModel());
        this.shadowRadius = 1.2F;
    }
}
