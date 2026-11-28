package com.macuguita;

import net.to0pa.npc_assembler.program.BlockCategory;

public class MyModBlockCategories {

    public static final BlockCategory EXAMPLE = BlockCategory.register(NPCAssemblerExampleAddon.id("example"));

    public static void init() {
        NPCAssemblerExampleAddon.LOGGER.info("Registering BlockCategories");
    }
}
