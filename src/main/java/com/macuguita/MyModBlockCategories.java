package com.macuguita;

import net.minecraft.core.Registry;
import net.to0pa.npc_assembler.program.BlockCategory;
import net.to0pa.npc_assembler.registry.NpcAssemblerRegistries;

public class MyModBlockCategories {

    public static final BlockCategory EXAMPLE = Registry.register(NpcAssemblerRegistries.BLOCK_CATEGORIES,
            NPCAssemblerExampleAddon.id("example"), new BlockCategory());

    public static void init() {
        NPCAssemblerExampleAddon.LOGGER.info("Registering BlockCategories");
    }
}
