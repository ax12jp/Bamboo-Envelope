/*
 * Copyright (c) The Simulated Team / The Creators of Aeronautics
 * Released under the MIT License
 * https://opensource.org
 *
 * Modifications:
 * Copyright (c) 2026 a111111111111
 */
package io.github.ax12jp.bamboo_envelope.envelope;

import com.simibubi.create.api.schematic.requirement.SpecialBlockItemRequirement;
import com.simibubi.create.content.decoration.encasing.CasingBlock;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import dev.ryanhcode.sable.api.block.BlockWithSubLevelCollisionCallback;
import dev.ryanhcode.sable.api.physics.callback.BlockSubLevelCollisionCallback;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class BambooEnvelopeBlock extends CasingBlock implements SpecialBlockItemRequirement, BlockWithSubLevelCollisionCallback {
    private static final BlockPos[] DIRECTION_OFFSETS = new BlockPos[]{new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 1, 0), new BlockPos(0, -1, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1), new BlockPos(1, 1, 0), new BlockPos(-1, -1, 0), new BlockPos(1, -1, 0), new BlockPos(-1, 1, 0), new BlockPos(1, 0, 1), new BlockPos(-1, 0, -1), new BlockPos(1, 0, -1), new BlockPos(-1, 0, 1), new BlockPos(0, 1, 1), new BlockPos(0, -1, -1), new BlockPos(0, -1, 1), new BlockPos(0, 1, -1)};

    public BambooEnvelopeBlock(final Properties properties) {
        super(properties);
    }



    @Override
    protected int getLightBlock(final BlockState state, final BlockGetter level, final BlockPos pos) {
        return 1;
    }

    @Override
    protected ItemInteractionResult useItemOn(final ItemStack itemStack, final BlockState blockState, final Level level, final BlockPos blockPos, final Player player, final InteractionHand interactionHand, final BlockHitResult blockHitResult) {
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    public ItemStack getCloneItemStack(final LevelReader levelReader, final BlockPos blockPos, final BlockState blockState) {
        return EnvelopeBlock.BAMBOO_ENVELOPE_BLOCK.asStack();
    }

    @Override
    public void fallOn(final Level pLevel, final BlockState pState, final BlockPos pPos, final Entity pEntity, final float pFallDistance) {
        if (pEntity.isSuppressingBounce()) {
            super.fallOn(pLevel, pState, pPos, pEntity, pFallDistance);
        } else {
            pEntity.causeFallDamage(pFallDistance, 0.0F, pLevel.damageSources().fall());
        }

    }

    @Override
    public void updateEntityAfterFallOn(final BlockGetter pLevel, final Entity pEntity) {
        if (pEntity.isSuppressingBounce()) {
            super.updateEntityAfterFallOn(pLevel, pEntity);
        } else {
            this.bounceUp(pEntity);
        }
    }

    private void bounceUp(final Entity entity) {
        final Vec3 vec3 = entity.getDeltaMovement();
        if (vec3.y < 0.0) {
            final double scale = 0.65 * (entity instanceof LivingEntity ? 1.0 : 0.8);
            entity.setDeltaMovement(vec3.x, -vec3.y * scale, vec3.z);
        }
    }

    @Override
    public ItemRequirement getRequiredItems(BlockState state, @Nullable BlockEntity blockEntity) {
        ItemStack stack = EnvelopeBlock.BAMBOO_ENVELOPE_BLOCK.asStack();
        return new ItemRequirement(ItemRequirement.ItemUseType.CONSUME, stack);
    }

    @Override
    public BlockSubLevelCollisionCallback sable$getCallback() {
        return EnvelopeFragileCallBack.INSTANCE;
    }
}
