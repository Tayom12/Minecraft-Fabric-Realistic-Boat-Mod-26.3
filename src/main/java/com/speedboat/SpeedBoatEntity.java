package com.speedboat;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * 4-seat speed boat. Extends the vanilla boat so water physics, steering,
 * buoyancy and item pickup all work like a normal boat, but faster.
 */
public class SpeedBoatEntity extends Boat {
	/** Max horizontal speed in blocks/tick (vanilla boat is about 0.4). */
	private static final double MAX_SPEED = 0.75;
	/** Extra acceleration multiplier per tick while moving. */
	private static final double BOOST = 1.035;

	public SpeedBoatEntity(EntityType<? extends Boat> type, Level level) {
		super(type, level, () -> ModItems.SPEED_BOAT);
	}

	@Override
	protected int getMaxPassengers() {
		return 4;
	}

	@Override
	protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions dimensions, float scale) {
		int i = Math.max(0, this.getPassengers().indexOf(passenger));
		// two front seats (driver first), two rear seats
		double forward = i < 2 ? 0.45 : -0.55;
		double side = (i % 2 == 0) ? -0.3 : 0.3;
		return new Vec3(forward, 0.25, side)
				.yRot(-this.getYRot() * ((float) Math.PI / 180F) - ((float) Math.PI / 2F));
	}

	@Override
	public void tick() {
		super.tick();
		if (this.isControlledByLocalInstance() && this.getControllingPassenger() != null && this.isInWater()) {
			Vec3 v = this.getDeltaMovement();
			double h = Math.sqrt(v.x * v.x + v.z * v.z);
			if (h > 0.15 && h < MAX_SPEED) {
				double f = Math.min(BOOST, MAX_SPEED / h);
				this.setDeltaMovement(v.x * f, v.y, v.z * f);
			}
		}
	}
}
