package com.clumps.manager;

import java.util.*;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.util.math.Vec3d;
import com.clumps.Clumps;

public class XPClumpManager {
	private static final double CLUMP_RADIUS = 8.0;
	private static final int MIN_ORBS_TO_CLUMP = 3;

	public void initialize() {
		Clumps.LOGGER.info("XPClumpManager initialized");
	}

	public void clumpNearbyOrbs(List<ExperienceOrbEntity> orbs) {
		if (orbs.size() < MIN_ORBS_TO_CLUMP) {
			return;
		}

		Set<ExperienceOrbEntity> processed = new HashSet<>();
		List<List<ExperienceOrbEntity>> clumps = new ArrayList<>();

		for (ExperienceOrbEntity orb : orbs) {
			if (processed.contains(orb)) {
				continue;
			}

			List<ExperienceOrbEntity> clump = new ArrayList<>();
			clump.add(orb);
			processed.add(orb);

			Vec3d orbPos = orb.getPos();

			for (ExperienceOrbEntity other : orbs) {
				if (!processed.contains(other)) {
					double distance = orbPos.distanceTo(other.getPos());
					if (distance <= CLUMP_RADIUS) {
						clump.add(other);
						processed.add(other);
					}
				}
			}

			if (clump.size() >= MIN_ORBS_TO_CLUMP) {
				clumps.add(clump);
			}
		}
	}

	public double getClumpRadius() {
		return CLUMP_RADIUS;
	}
}