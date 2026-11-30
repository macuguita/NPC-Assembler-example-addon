package com.macuguita;

import net.to0pa.npc_assembler.api.BlockContext;
import net.to0pa.npc_assembler.api.BlockKind;
import net.to0pa.npc_assembler.api.BlockResult;
import net.to0pa.npc_assembler.api.Program;
import net.to0pa.npc_assembler.impl.backport.valueio.ValueInput;
import net.to0pa.npc_assembler.impl.backport.valueio.ValueOutput;

public class HealingProgram extends Program {

    public float amount;

    protected HealingProgram(String id, float amount) {
        super(id);
        this.amount = amount;
    }

    @Override
    public BlockResult run(BlockContext context) {
        context.player().heal(amount);
        return super.run(context);
    }

    @Override
    public BlockKind kind() {
        return MyModBlockKinds.HEALING;
    }

    @Override
    protected void write(ValueOutput output) {
        output.putFloat("amount", amount);
    }

    @Override
    public Program copy() {
        return new HealingProgram(null, amount);
    }

    public static HealingProgram read(String id, ValueInput input) {
        return new HealingProgram(id, input.getFloatOr("amount", 0));
    }
}
