/*
 * This file is part of the Yet Another Carpet Addition project, licensed under the
 * GNU Lesser General Public License v3.0
 *
 * Copyright (C) 2026  Ryan100c and contributors
 *
 * Yet Another Carpet Addition is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Yet Another Carpet Addition is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Yet Another Carpet Addition.  If not, see <https://www.gnu.org/licenses/>.
 */

package mypals.ml.mixin.features.blocksPlaceAtAnywhere;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import mypals.ml.settings.YetAnotherCarpetAdditionRules;
//#if MC >= 260300
//$$ import net.minecraft.world.level.block.RedstoneWireBlock;
//#else
import net.minecraft.world.level.block.RedStoneWireBlock;
//#endif
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//#if MC >= 260300
//$$ @Mixin(RedstoneWireBlock.class)
//#else
@Mixin(RedStoneWireBlock.class)
//#endif
public abstract class RedStoneWireBlockMixin {
    // getConnectingSide also calls canSurviveOn to decide whether wire climbs a block.
    @ModifyExpressionValue(
            method = "updateShape",
            at = @At(
                    value = "INVOKE",
                    //#if MC >= 260300
                    //$$ target = "Lnet/minecraft/world/level/block/RedstoneWireBlock;canSurviveOn(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z"
                    //#else
                    target = "Lnet/minecraft/world/level/block/RedStoneWireBlock;canSurviveOn(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z"
                    //#endif
            )
    )
    private boolean allowUnsupportedWire(boolean original) {
        return original || YetAnotherCarpetAdditionRules.blocksPlaceAtAnywhere;
    }
}
