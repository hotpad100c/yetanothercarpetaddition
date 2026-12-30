/*
 * This file is part of the Yet Another Carpet Addition project, licensed under the
 * GNU Lesser General Public License v3.0
 *
 * Copyright (C) 2025  Ryan100c and contributors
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

package mypals.ml;

import mypals.ml.commands.HopperCounterRequestCommand;
import mypals.ml.features.selectiveFreeze.SelectiveFreezeManager;
import mypals.ml.network.OptionalFreezePayload;
import mypals.ml.network.server.CountersPacketPayload;
import mypals.ml.screen.countersViewerScreen.CounterViewerScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

public class YetAnotherCarpetAdditionClient implements ClientModInitializer {
    public static SelectiveFreezeManager selectiveFreezeManager = new SelectiveFreezeManager();

    @Override
    @SuppressWarnings("resource")
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(OptionalFreezePayload.ID,
                //#if MC >= 12006
                (payload, context) -> context.client().execute(() -> {
                //#else
                //$$ (client, handler, buf, responseSender) -> client.execute(() -> {
                //$$     OptionalFreezePayload payload = new OptionalFreezePayload(buf);
                //#endif
                    switch (payload.phase().toLowerCase()) {
                        case "worldborder":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingWorldBorder = payload.freeze();
                            break;
                        case "weather":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingWeather = payload.freeze();
                            break;
                        case "time":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingTime = payload.freeze();
                            break;
                        case "tileblocks":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingTileBlocks = payload.freeze();
                            break;
                        case "tilefluids":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingTileFluids = payload.freeze();
                            break;
                        case "tiletick":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingTileTick = payload.freeze();
                            break;
                        case "raid":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingRaid = payload.freeze();
                            break;
                        case "chunkmanager":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingChunkManager = payload.freeze();
                            break;
                        case "blockevents":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingBlockEvents = payload.freeze();
                            break;
                        case "dragonfight":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingDragonFight = payload.freeze();
                            break;
                        case "entitydespawn":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopCheckEntityDespawn = payload.freeze();
                            break;
                        case "entities":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingEntities = payload.freeze();
                            break;
                        case "blockentities":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingBlockEntities = payload.freeze();
                            break;
                        case "spawners":
                            YetAnotherCarpetAdditionClient.selectiveFreezeManager.stopTickingSpawners = payload.freeze();
                            break;
                        default:

                    }
                }));
        ClientPlayNetworking.registerGlobalReceiver(CountersPacketPayload.ID,
                //#if MC >= 12006
                (payload, context) -> context.client().execute(() -> {
                    Minecraft client = context.client();
                //#else
                //$$ (client, player, buf, packetSender) -> client.execute(() -> {
                //$$   CountersPacketPayload payload = new CountersPacketPayload(buf);
                //#endif
                    //#if MC >= 260100
                    //$$ client.setScreenAndShow(new CounterViewerScreen(payload.currentRecords()));
                    //#else
                    client.setScreen(new CounterViewerScreen(payload.currentRecords()));
                    //#endif
                }));
        ClientCommandRegistrationCallback.EVENT.register(HopperCounterRequestCommand::registerCommand);

    }
}