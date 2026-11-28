package com.macuguita.client;

import com.macuguita.HealingProgram;
import com.macuguita.MyModBlockKinds;
import net.fabricmc.api.ClientModInitializer;
import net.to0pa.npc_assembler.client.editor.BlockEditor;
import net.to0pa.npc_assembler.client.editor.BlockEditors;
import net.to0pa.npc_assembler.client.editor.BlockPanel;
import net.to0pa.npc_assembler.program.NpcProgram;

public class NPCAssemblerExampleAddonClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		BlockEditors.register(MyModBlockKinds.HEALING, new BlockEditor<HealingProgram>() {
			@Override
			public String summary(HealingProgram block, NpcProgram program) {
				return block.amount + " HP";
			}

			@Override
			public void buildPanel(BlockPanel panel, HealingProgram block) {
				panel.numberField("npc-assembler-example-addon.editor.heal_amount", block.amount,
						value -> block.amount = (float) value);
			}
		});
	}
}