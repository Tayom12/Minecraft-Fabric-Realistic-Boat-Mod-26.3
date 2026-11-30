package com.speedboat.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.speedboat.SpeedBoatEntity;
import com.speedboat.SpeedBoatMod;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;

public class SpeedBoatRenderer extends EntityRenderer<SpeedBoatEntity, SpeedBoatRenderState> {
	private static final Identifier WHITE = SpeedBoatMod.id("textures/entity/white.png");

	public SpeedBoatRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	public SpeedBoatRenderState createRenderState() {
		return new SpeedBoatRenderState();
	}

	@Override
	public void extractRenderState(SpeedBoatEntity entity, SpeedBoatRenderState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		state.heading = entity.getViewYRot(partialTick);
	}

	@Override
	public void submit(SpeedBoatRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
		poseStack.pushPose();
		poseStack.translate(0.0, -0.05, 0.0);
		poseStack.mulPose(Axis.YP.rotationDegrees(-state.heading));
		final int light = state.lightCoords;
		collector.submitCustomGeometry(poseStack, RenderTypes.entityCutoutNoCull(WHITE),
				(pose, consumer) -> BoatGeometry.opaque(consumer, pose, light));
		collector.submitCustomGeometry(poseStack, RenderTypes.entityTranslucent(WHITE),
				(pose, consumer) -> BoatGeometry.glass(consumer, pose, light));
		poseStack.popPose();
		super.submit(state, poseStack, collector, cameraState);
	}
}
