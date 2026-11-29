package com.macuguita;

import net.minecraft.core.Registry;
import net.to0pa.npc_assembler.program.BlockKind;
import net.to0pa.npc_assembler.registry.NpcAssemblerRegistries;

public class MyModBlockKinds {

    public static final BlockKind HEALING = Registry.register(NpcAssemblerRegistries.BLOCK_KINDS,
            NPCAssemblerExampleAddon.id("heal"),
            BlockKind.builder(
                            (id, input) -> new HealingProgram(id, input.getFloatOr("amount", 0)),
                            () -> new HealingProgram(null, 0)
                    ).category(MyModBlockCategories.EXAMPLE)
                    .build());

    public static void init() {
        NPCAssemblerExampleAddon.LOGGER.info("Registering BlockKinds");
    }
}
