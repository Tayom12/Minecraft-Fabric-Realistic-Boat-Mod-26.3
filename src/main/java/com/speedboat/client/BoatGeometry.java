package com.speedboat.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

/**
 * Hand-built geometry for the speed boat. Model space: +Z is the bow, +X is the
 * boat's right side, Y is up, origin is the centre of the hull at keel height.
 */
final class BoatGeometry {
	private static final int HULL = 0xFF141A22;
	private static final int DECK = 0xFF232A33;
	private static final int DARK = 0xFF0D1015;
	private static final int CYAN = 0xFF1AE8FF;
	private static final int TEAL = 0xFF0C6C7A;
	private static final int WHITE = 0xFFF0F0F0;
	private static final int GLASS = 0x70A9E6F2;

	private static final int FULL_BRIGHT = 0xF000F0;
	private static final int NO_OVERLAY = 0xA0000;

	private static final float Y_TOP = 0.62F;

	/** Hull stations: z, half-width at gunwale, half-width at keel (stern to bow). */
	private static final float[][] ST = {
			{-1.4F, 0.72F, 0.40F},
			{-0.4F, 0.80F, 0.45F},
			{0.7F, 0.76F, 0.40F},
			{1.2F, 0.46F, 0.20F},
			{1.7F, 0.04F, 0.02F}
	};

	/** Seat centres: {z, x}. Matches SpeedBoatEntity passenger positions. */
	private static final float[][] SEATS = {
			{0.45F, -0.3F}, {0.45F, 0.3F}, {-0.55F, -0.3F}, {-0.55F, 0.3F}
	};

	private BoatGeometry() {}

	static void opaque(VertexConsumer vc, PoseStack.Pose p, int light) {
		hull(vc, p, light);
		trims(vc, p);
		seats(vc, p, light);
		console(vc, p, light);
		windshieldFrame(vc, p, light);
		arch(vc, p, light);
	}

	static void glass(VertexConsumer vc, PoseStack.Pose p, int light) {
		quad(vc, p, GLASS, light, 0F, 0.55F, 0.83F,
				pt(-0.58F, 0.62F, 0.97F), pt(0.58F, 0.62F, 0.97F),
				pt(0.58F, 1.12F, 0.64F), pt(-0.58F, 1.12F, 0.64F));
	}

	// ---------------------------------------------------------------- parts

	private static void hull(VertexConsumer vc, PoseStack.Pose p, int light) {
		for (int i = 0; i < ST.length - 1; i++) {
			float[] a = ST[i];
			float[] b = ST[i + 1];
			for (int s = -1; s <= 1; s += 2) {
				quad(vc, p, HULL, light, s * 0.94F, 0.34F, 0F,
						pt(s * a[1], Y_TOP, a[0]), pt(s * b[1], Y_TOP, b[0]),
						pt(s * b[2], 0F, b[0]), pt(s * a[2], 0F, a[0]));
			}
			quad(vc, p, DARK, light, 0F, -1F, 0F,
					pt(-a[2], 0F, a[0]), pt(a[2], 0F, a[0]),
					pt(b[2], 0F, b[0]), pt(-b[2], 0F, b[0]));
			if (a[0] >= 0.69F) {
				// bow deck
				quad(vc, p, DECK, light, 0F, 1F, 0F,
						pt(-a[1], Y_TOP, a[0]), pt(a[1], Y_TOP, a[0]),
						pt(b[1], Y_TOP, b[0]), pt(-b[1], Y_TOP, b[0]));
			} else {
				// cockpit floor
				float t = 0.22F / Y_TOP;
				float wa = a[2] + (a[1] - a[2]) * t;
				float wb = b[2] + (b[1] - b[2]) * t;
				quad(vc, p, DECK, light, 0F, 1F, 0F,
						pt(-wa, 0.22F, a[0]), pt(wa, 0.22F, a[0]),
						pt(wb, 0.22F, b[0]), pt(-wb, 0.22F, b[0]));
			}
		}
		// transom
		quad(vc, p, HULL, light, 0F, 0F, -1F,
				pt(-ST[0][1], Y_TOP, -1.4F), pt(ST[0][1], Y_TOP, -1.4F),
				pt(ST[0][2], 0F, -1.4F), pt(-ST[0][2], 0F, -1.4F));
	}

	/** Neon gunwale line and teal side accent (neon is always fully lit). */
	private static void trims(VertexConsumer vc, PoseStack.Pose p) {
		for (int i = 0; i < ST.length - 1; i++) {
			float z0 = ST[i][0];
			float z1 = ST[i + 1][0];
			for (int s = -1; s <= 1; s += 2) {
				quad(vc, p, CYAN, FULL_BRIGHT, s * 0.94F, 0.34F, 0F,
						pt(s * (wAt(z0, Y_TOP) + 0.012F), Y_TOP, z0),
						pt(s * (wAt(z1, Y_TOP) + 0.012F), Y_TOP, z1),
						pt(s * (wAt(z1, Y_TOP - 0.05F) + 0.012F), Y_TOP - 0.05F, z1),
						pt(s * (wAt(z0, Y_TOP - 0.05F) + 0.012F), Y_TOP - 0.05F, z0));
			}
		}
		float z0 = -0.9F;
		float z1 = 0.5F;
		float h0 = 0.14F;
		float h1 = 0.36F;
		for (int s = -1; s <= 1; s += 2) {
			quad(vc, p, TEAL, FULL_BRIGHT, s * 0.94F, 0.34F, 0F,
					pt(s * (wAt(z0, h0) + 0.012F), h0, z0),
					pt(s * (wAt(z1, h0) + 0.012F), h0, z1),
					pt(s * (wAt(z1, h1) + 0.012F), h1, z1),
					pt(s * (wAt(z0, h1) + 0.012F), h1, z0));
		}
	}

	private static void seats(VertexConsumer vc, PoseStack.Pose p, int light) {
		for (float[] seat : SEATS) {
			float z = seat[0];
			float x = seat[1];
			box(vc, p, WHITE, light, x - 0.22F, 0.22F, z - 0.2F, x + 0.22F, 0.42F, z + 0.2F);
			box(vc, p, WHITE, light, x - 0.22F, 0.42F, z - 0.26F, x + 0.22F, 0.98F, z - 0.12F);
		}
	}

	private static void console(VertexConsumer vc, PoseStack.Pose p, int light) {
		box(vc, p, DARK, light, -0.5F, Y_TOP, 0.72F, 0.5F, 0.8F, 0.95F);
		box(vc, p, CYAN, FULL_BRIGHT, -0.45F, 0.8F, 0.74F, 0.45F, 0.82F, 0.76F);
	}

	private static void windshieldFrame(VertexConsumer vc, PoseStack.Pose p, int light) {
		for (int s = -1; s <= 1; s += 2) {
			float a = s * 0.58F;
			float b = s * 0.66F;
			slantBox(vc, p, DARK, light, Math.min(a, b), Math.max(a, b), 0.62F, 0.95F, 1.12F, 0.62F, 0.05F);
		}
		box(vc, p, DARK, light, -0.66F, 1.1F, 0.6F, 0.66F, 1.16F, 0.68F);
	}

	private static void arch(VertexConsumer vc, PoseStack.Pose p, int light) {
		for (int s = -1; s <= 1; s += 2) {
			float a = s * 0.62F;
			float b = s * 0.78F;
			slantBox(vc, p, DARK, light, Math.min(a, b), Math.max(a, b), 0.55F, -1.25F, 1.98F, -0.35F, 0.14F);
			float c = s * 0.78F;
			float d = s * 0.795F;
			slantBox(vc, p, CYAN, FULL_BRIGHT, Math.min(c, d), Math.max(c, d), 0.55F, -1.25F + 0.045F, 1.98F, -0.35F + 0.045F, 0.05F);
		}
		// canopy
		box(vc, p, DARK, light, -0.9F, 1.96F, -0.65F, 0.9F, 2.06F, 0.95F);
		box(vc, p, CYAN, FULL_BRIGHT, -0.9F, 1.99F, 0.95F, 0.9F, 2.03F, 0.97F);
	}

	// -------------------------------------------------------------- helpers

	/** Half-width of the hull at depth z and height h (linear between stations). */
	private static float wAt(float z, float h) {
		int i = 0;
		while (i < ST.length - 2 && z > ST[i + 1][0]) {
			i++;
		}
		float[] a = ST[i];
		float[] b = ST[i + 1];
		float t = (z - a[0]) / (b[0] - a[0]);
		t = Math.max(0F, Math.min(1F, t));
		float top = a[1] + (b[1] - a[1]) * t;
		float bot = a[2] + (b[2] - a[2]) * t;
		return bot + (top - bot) * (h / Y_TOP);
	}

	private static float[] pt(float x, float y, float z) {
		return new float[] {x, y, z};
	}

	private static void box(VertexConsumer vc, PoseStack.Pose p, int color, int light,
			float x0, float y0, float z0, float x1, float y1, float z1) {
		quad(vc, p, color, light, 0F, 1F, 0F, pt(x0, y1, z0), pt(x0, y1, z1), pt(x1, y1, z1), pt(x1, y1, z0));
		quad(vc, p, color, light, 0F, -1F, 0F, pt(x0, y0, z0), pt(x1, y0, z0), pt(x1, y0, z1), pt(x0, y0, z1));
		quad(vc, p, color, light, 0F, 0F, -1F, pt(x0, y0, z0), pt(x0, y1, z0), pt(x1, y1, z0), pt(x1, y0, z0));
		quad(vc, p, color, light, 0F, 0F, 1F, pt(x0, y0, z1), pt(x1, y0, z1), pt(x1, y1, z1), pt(x0, y1, z1));
		quad(vc, p, color, light, -1F, 0F, 0F, pt(x0, y0, z0), pt(x0, y0, z1), pt(x0, y1, z1), pt(x0, y1, z0));
		quad(vc, p, color, light, 1F, 0F, 0F, pt(x1, y0, z0), pt(x1, y1, z0), pt(x1, y1, z1), pt(x1, y0, z1));
	}

	/** A box whose top end is shifted in Z, for slanted pillars and frames. */
	private static void slantBox(VertexConsumer vc, PoseStack.Pose p, int color, int light,
			float x0, float x1, float yb, float zb, float yt, float zt, float d) {
		float[] b0 = pt(x0, yb, zb);
		float[] b1 = pt(x1, yb, zb);
		float[] b2 = pt(x1, yb, zb + d);
		float[] b3 = pt(x0, yb, zb + d);
		float[] t0 = pt(x0, yt, zt);
		float[] t1 = pt(x1, yt, zt);
		float[] t2 = pt(x1, yt, zt + d);
		float[] t3 = pt(x0, yt, zt + d);
		quad(vc, p, color, light, 0F, 0F, -1F, b0, b1, t1, t0);
		quad(vc, p, color, light, 0F, 0F, 1F, b3, b2, t2, t3);
		quad(vc, p, color, light, -1F, 0F, 0F, b0, b3, t3, t0);
		quad(vc, p, color, light, 1F, 0F, 0F, b1, b2, t2, t1);
		quad(vc, p, color, light, 0F, 1F, 0F, t0, t1, t2, t3);
		quad(vc, p, color, light, 0F, -1F, 0F, b0, b1, b2, b3);
	}

	private static void quad(VertexConsumer vc, PoseStack.Pose p, int color, int light,
			float nx, float ny, float nz, float[] a, float[] b, float[] c, float[] d) {
		vertex(vc, p, a, 0F, 0F, color, light, nx, ny, nz);
		vertex(vc, p, b, 1F, 0F, color, light, nx, ny, nz);
		vertex(vc, p, c, 1F, 1F, color, light, nx, ny, nz);
		vertex(vc, p, d, 0F, 1F, color, light, nx, ny, nz);
	}

	private static void vertex(VertexConsumer vc, PoseStack.Pose p, float[] v, float u, float w,
			int color, int light, float nx, float ny, float nz) {
		vc.addVertex(p, v[0], v[1], v[2])
				.setColor(color)
				.setUv(u, w)
				.setOverlay(NO_OVERLAY)
				.setLight(light)
				.setNormal(p, nx, ny, nz);
	}
}
