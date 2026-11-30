package me.jddev0.eplib;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(value = "eplib", dist = Dist.CLIENT)
public class EPLibModClient {
    public EPLibModClient(IEventBus modEventBus) {}
}
