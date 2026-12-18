package fuzs.opentogether.common.data.tags;

import fuzs.opentogether.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagAppender;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

public class ModBlockTagsProvider extends AbstractTagsProvider<Block> {

    public ModBlockTagsProvider(DataProviderContext context) {
        super(Registries.BLOCK, context);
    }

    @Override
    public void addTags(HolderLookup.Provider registries) {
        addCommonDoors(this.tag(ModTags.Blocks.DOUBLE_DOORS_BLOCK_TAG));
        addCommonFenceGates(this.tag(ModTags.Blocks.DOUBLE_FENCE_GATES_BLOCK_TAG));
        addCommonTrapdoors(this.tag(ModTags.Blocks.DOUBLE_TRAPDOORS_BLOCK_TAG));
    }

    public static AbstractTagAppender<Block> addCommonDoors(AbstractTagAppender<Block> tagAppender) {
        return tagAppender.addTag(BlockTags.DOORS);
    }

    public static AbstractTagAppender<Block> addCommonFenceGates(AbstractTagAppender<Block> tagAppender) {
        return tagAppender.addTag(BlockTags.FENCE_GATES);
    }

    public static AbstractTagAppender<Block> addCommonTrapdoors(AbstractTagAppender<Block> tagAppender) {
        return tagAppender.addTag(BlockTags.TRAPDOORS);
    }
}
