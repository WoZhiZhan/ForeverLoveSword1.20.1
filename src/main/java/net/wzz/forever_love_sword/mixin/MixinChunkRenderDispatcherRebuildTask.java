package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ChunkBufferBuilderPack;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import net.minecraft.client.renderer.chunk.RenderChunkRegion;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;
import net.wzz.forever_love_sword.item.SuperRenderDeadItem;
import net.wzz.forever_love_sword.util.RenderUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;
import java.util.Iterator;

@Mixin(ChunkRenderDispatcher.RenderChunk.RebuildTask.class)
public abstract class MixinChunkRenderDispatcherRebuildTask {

    @Shadow @Nullable protected RenderChunkRegion region;

    @Inject(method = "compile", at = @At("TAIL"))
    public void compile(float p_234468_, float p_234469_, float p_234470_, ChunkBufferBuilderPack p_234471_, CallbackInfoReturnable<ChunkRenderDispatcher.RenderChunk.RebuildTask.CompileResults> cir) {
        BlockPos blockpos = new BlockPos(0,0,0);
        BlockPos blockpos1 = blockpos.offset(15, 15, 15);
        VisGraph visgraph = new VisGraph();
        RenderChunkRegion renderchunkregion = this.region;
        this.region = null;
        if (renderchunkregion != null) {
            ModelBlockRenderer.enableCaching();
            RandomSource randomsource = RandomSource.create();
            BlockRenderDispatcher blockrenderdispatcher = Minecraft.getInstance().getBlockRenderer();
            Iterator<BlockPos> var15 = BlockPos.betweenClosed(blockpos, blockpos1).iterator();
            while (true) {
                BlockPos blockpos2;
                BlockState blockstate;
                do {
                    blockpos2 = var15.next();
                    blockstate = renderchunkregion.getBlockState(blockpos2);
                    if (blockstate.isSolidRender(renderchunkregion, blockpos2)) {
                        visgraph.setOpaque(blockpos2);
                    }
                } while (blockstate.getRenderShape() == RenderShape.INVISIBLE);
                BakedModel model = blockrenderdispatcher.getBlockModel(blockstate);
                ModelData modelData = model.getModelData(renderchunkregion, blockpos2, blockstate, ModelData.builder().build());
                randomsource.setSeed(blockstate.getSeed(blockpos2));
                for (RenderType ignored : model.getRenderTypes(blockstate, randomsource, modelData)) {
                    if (SuperRenderDeadItem.render)
                        RenderUtil.renderImage("death.png");
                }
            }
        }
    }
}
