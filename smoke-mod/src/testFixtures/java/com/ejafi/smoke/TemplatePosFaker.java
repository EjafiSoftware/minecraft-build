package com.ejafi.smoke;

import net.datafaker.Faker;
import net.minecraft.core.BlockPos;

public final class TemplatePosFaker {
    public static final int TEMPLATE_SIZE = 7;

    private final int x;
    private final int y;
    private final int z;

    public TemplatePosFaker(Faker faker) {
        x = faker.number().numberBetween(0, TEMPLATE_SIZE);
        y = faker.number().numberBetween(0, TEMPLATE_SIZE);
        z = faker.number().numberBetween(0, TEMPLATE_SIZE);
    }

    public BlockPos generate() {
        return new BlockPos(x, y, z);
    }
}
