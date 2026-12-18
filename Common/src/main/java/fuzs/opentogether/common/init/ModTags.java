package fuzs.opentogether.common.init;

import fuzs.opentogether.common.OpenTogether;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        /**
         * Blocks that may act as double doors and can open together.
         * <p>
         * Limited to {@link net.minecraft.world.level.block.DoorBlock}.
         */
        public static final TagKey<Block> DOUBLE_DOORS_BLOCK_TAG = register("double_doors");
        /**
         * Blocks that may act as double fence gates and can open together.
         * <p>
         * Limited to {@link net.minecraft.world.level.block.FenceGateBlock}.
         */
        public static final TagKey<Block> DOUBLE_FENCE_GATES_BLOCK_TAG = register("double_fence_gates");
        /**
         * Blocks that may act as double trapdoors and can open together.
         * <p>
         * Limited to {@link net.minecraft.world.level.block.TrapDoorBlock}.
         */
        public static final TagKey<Block> DOUBLE_TRAPDOORS_BLOCK_TAG = register("double_trapdoors");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, OpenTogether.id(name));
        }
    }
}
