/*
 * MIT License
 *
 * Copyright (c) 2026 downloadableduck
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package com.jeff.pets.client.network;

import com.google.gson.Gson;
import com.jeff.pets.client.Central;
import com.jeff.pets.client.Utils;
import com.jeff.pets.client.network.payload.*;
import com.jeff.pets.mob.AbstractPet;
import io.ably.lib.realtime.AblyRealtime;
import io.ably.lib.realtime.Channel;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.ClientOptions;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.jeff.pets.client.Central.CONFIG;
import static com.jeff.pets.client.network.PetsNetworked.LOGGER;

public class NetworkManager {

    /**
     * Informative variable
     */
    public static final float protocolVersion = 1.1f;
    public static final Map<UUID, AbstractPet> map = new ConcurrentHashMap<>();
    private static final NetworkManager INSTANCE = new NetworkManager();
    private static final long delay = 200;
    private static long lastMessage = 0;
    private final Gson GSON = new Gson();
    private final ClientOptions options;
    private AblyRealtime ably;
    private Channel channel;

    public NetworkManager() {
        this.options = new ClientOptions();
        this.options.authUrl = "https://petsmod.downloadableduck.workers.dev";
        this.options.echoMessages = false;
        this.options.logLevel = Central.get().devEnv ? 2 : 0;
    }

    public static NetworkManager get() {
        return INSTANCE;
    }

    public void connect(String ip) {
        this.log("Connected");
        try {
            ably = new AblyRealtime(this.options);
            String channelName = "petsmod:server:" + this.getIp(ip);
            this.log(channelName);
            channel = ably.channels.get(channelName);
            channel.subscribe("requestPetState", (_) -> {
                try {
                    this.log("Received a request for current pet state");
                    Minecraft.getInstance().execute(() -> this.broadcastGeneral(Objects.requireNonNull(Minecraft.getInstance().player).getStringUUID(), CONFIG.petOn, CONFIG.activePet, Utils.getActivePetName(), Utils.getActivePetSkin(), CONFIG.isBaby, CONFIG.wanderingEnabled));
                } catch (Throwable t) {
                    this.log(t);
                }
            });

            channel.subscribe("pets_general", (message) -> {
                try {
                    String json = (String) message.data;
                    GeneralPetsPayload payload = GSON.fromJson(json, com.jeff.pets.client.network.payload.GeneralPetsPayload.class);
                    if (this.isMe(payload.uuid)) return;
                    this.log("Received packet: {}", message.data);
                    Minecraft.getInstance().execute(() -> {
                        AbstractPet pet = Utils.getPet(payload.petSpecies);
                        Player player = Objects.requireNonNull(Minecraft.getInstance().level).getPlayerByUUID(payload.playerUUID);
                        AbstractPet entity = map.get(Objects.requireNonNull(player).getUUID());
                        if (entity != null) {
                            Utils.despawnEntity(entity);
                        }
                        if (player.getUUID().equals(payload.playerUUID)) {
                            Utils.summonPet(pet, payload.petName, player);
                            if (pet != null) {
                                pet.petSkin = payload.petSkin;
                                pet.setBaby(payload.isBaby);
                                pet.shouldWander = payload.shouldWander;
                                this.put(player.getUUID(), pet);
                            }
                        }
                    });
                } catch (Exception e) {
                    this.log(e);
                }
            });
            channel.subscribe("pets_skin_change", (message) -> {
                try {
                    String json = (String) message.data;
                    ChangePetSkinPayload payload = GSON.fromJson(json, ChangePetSkinPayload.class);
                    if (this.isMe(payload.uuid)) return;
                    Minecraft.getInstance().execute(() -> {
                        AbstractPet pet = map.get(UUID.fromString(payload.uuid));
                        if (!Objects.equals(payload.petSkin, "baby") && !Objects.equals(payload.petSkin, "adult")) {
                            pet.petSkin = payload.petSkin;
                            this.log("Received pet skin packet: {}", message.data + " pet skin is now: " + pet.petSkin);
                        } else {
                            pet.setBaby(Objects.equals(payload.petSkin, "baby"));
                        }
                    });
                } catch (Exception e) {
                    this.log(e);
                }
            });
            channel.subscribe("pets_name_change", message -> {
                try {
                    String json = (String) message.data;
                    ChangePetNamePayload payload = GSON.fromJson(json, ChangePetNamePayload.class);
                    if (this.isMe(payload.uuid)) return;
                    Minecraft.getInstance().execute(() -> {
                        AbstractPet pet = map.get(UUID.fromString(payload.uuid));
                        pet.setName(payload.petName);
                    });
                } catch (Exception e) {
                    this.log(e);
                }
            });
            channel.subscribe("teleport_pet", message -> {
                try {
                    String json = (String) message.data;
                    TeleportPetPayload payload = GSON.fromJson(json, TeleportPetPayload.class);
                    if (this.isMe(payload.uuid)) return;
                    Minecraft.getInstance().execute(() -> {
                        AbstractPet pet = map.get(UUID.fromString(payload.uuid));
                        pet.teleportTo(payload.x, payload.y, payload.z);
                    });
                } catch (Exception e) {
                    this.log(e);
                }
            });
            channel.subscribe("toggle_pet", message -> {
                try {
                    String json = (String) message.data;
                    TogglePetPayload payload = GSON.fromJson(json, TogglePetPayload.class);
                    if (this.isMe(payload.uuid)) return;
                    this.log("Received toggle pet payload: {}", payload);
                    Minecraft.getInstance().execute(() -> {
                        AbstractPet pet = map.get(UUID.fromString(payload.uuid));
                        if (payload.on) {
                            Player player = Objects.requireNonNull(Minecraft.getInstance().level).getPlayerByUUID(UUID.fromString(payload.uuid));
                            if (Objects.requireNonNull(player).getUUID().equals(Objects.requireNonNull(Minecraft.getInstance().player).getUUID()))
                                return;
                            if (player.getUUID().equals(UUID.fromString(payload.uuid))) {
                                Utils.summonPet(pet, payload.petName, player);
                                this.put(player.getUUID(), pet);
                            }
                        } else {
                            Utils.despawnEntity(pet);
                        }
                    });
                } catch (Exception e) {
                    this.log(e);
                }
            });
            channel.subscribe("toggle_baby", message -> {
                try {
                    String json = (String) message.data;
                    ToggleBabyPayload payload = GSON.fromJson(json, ToggleBabyPayload.class);
                    Player player = Objects.requireNonNull(Minecraft.getInstance().level).getPlayerByUUID(UUID.fromString(payload.uuid));
                    if (this.isMe(payload.uuid)) return;
                    this.log("Received baby toggle payload: {}", payload);
                    AbstractPet pet = map.get(Objects.requireNonNull(player).getUUID());
                    pet.setBaby(payload.isBaby);
                } catch (Exception e) {
                    this.log(e);
                }
            });

            channel.subscribe("put_on_head", message -> {
                try {
                    String json = (String) message.data;
                    PutPetOnHeadPayload payload = GSON.fromJson(json, PutPetOnHeadPayload.class);
                    Player player = Objects.requireNonNull(Minecraft.getInstance().level).getPlayerByUUID(UUID.fromString(payload.uuid));
                    if (this.isMe(payload.uuid)) return;
                    this.log("Received put on head packet: {}", payload);
                    AbstractPet pet = map.get(Objects.requireNonNull(player).getUUID());
                    if (payload.onHead) {
                        pet.startRiding(player);
                    } else {
                        pet.stopRiding();
                    }
                } catch (Exception e) {
                    this.log(e);
                }
            });

            channel.subscribe("bye", message -> {
                try {
                    String uuid = (String) message.data;
                    this.log("Received goodbye packet from: " + uuid);
                    Minecraft.getInstance().execute(() -> {
                        AbstractPet pet = map.get(UUID.fromString(uuid));
                        pet.discard();
                    });
                } catch (Exception e) {
                    this.log(e);
                }
            });

            this.requestPetState();
        } catch (AblyException e) {
            this.log(e.getMessage());
        }
    }

    public void disconnect() {
        this.log("Disconnected.");
        if (ably != null) {
            ably.close();
        }
    }

    public void broadcastGeneral(String playerUuid,
                                 boolean petOn, String petSpecies, String petName,
                                 String petSkin, boolean isBaby, boolean shouldWander) {
        if (shouldReturn()) return;
        if (channel != null) {
            GeneralPetsPayload payload = new GeneralPetsPayload(playerUuid, petOn, petSpecies, petName, petSkin, isBaby, shouldWander);
            String jsonPayload = GSON.toJson(payload);

            try {
                channel.publish("pets_general", jsonPayload);
                this.log("Sent general packet: {}", jsonPayload);
            } catch (AblyException e) {
                this.log(e.getMessage());
            }
        }
    }

    public void broadcastChangePetSkin(String uuid, String petSkin) {
        if (shouldReturn()) return;
        if (channel != null) {
            ChangePetSkinPayload payload = new ChangePetSkinPayload(uuid, petSkin);
            String jsonPayload = GSON.toJson(payload);

            try {
                channel.publish("pets_skin_change", jsonPayload);
                this.log("Sent pet skin packet: {}", jsonPayload);
            } catch (AblyException e) {
                this.log(e.getMessage());
            }
        }
    }

    public void broadcastChangePetName(String uuid, String petName) {
        if (shouldReturn()) return;
        if (channel != null) {
            ChangePetNamePayload payload = new ChangePetNamePayload(uuid, petName);
            String jsonPayload = GSON.toJson(payload);

            try {
                channel.publish("pets_name_change", jsonPayload);
                this.log("Sent pet name packet: {}", jsonPayload);
            } catch (AblyException e) {
                this.log(e.getMessage());
            }
        }
    }

    public void broadcastTeleportPet(String uuid, double x, double y, double z) {
        if (shouldReturn()) return;
        if (channel != null) {
            TeleportPetPayload payload = new TeleportPetPayload(uuid, x, y, z);
            String jsonPayload = GSON.toJson(payload);

            try {
                channel.publish("teleport_pet", jsonPayload);
                this.log("Sent pet teleport packet: {}", jsonPayload);
            } catch (AblyException e) {
                this.log(e.getMessage());
            }
        }
    }

    public void broadcastTogglePet(String uuid, String petName, boolean petOn) {
        if (shouldReturn()) return;
        if (channel != null) {
            TogglePetPayload payload = new TogglePetPayload(uuid, petOn, petName);
            String jsonPayload = GSON.toJson(payload);

            try {
                channel.publish("toggle_pet", jsonPayload);
                this.log("Sent toggle pet packet: {}", jsonPayload);
            } catch (AblyException e) {
                this.log(e.getMessage());
            }
        }
    }

    public void put(UUID uuid, AbstractPet pet) {
        map.put(uuid, pet);
    }

    private String getIp(String ip) {
        if (ip == null || ip.isEmpty()) {
            return "singleplayer";
        }

        String address = ip.split(":")[0].toLowerCase().trim();

        Pattern pattern = Pattern.compile("([^.]+?\\.(?:co\\.[a-z]{2}|[a-z]{2,}))(?::\\d+)?$", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(address);

        if (matcher.find()) {
            address = matcher.group(1);
        }
        return address.replaceAll("[^a-zA-Z0-9]", "_");
    }

    public void requestPetState() {
        if (shouldReturn()) return;
        if (channel != null) {
            try {
                channel.publish("requestPetState", "string");
                this.log("Sent a request for the pet state.");
            } catch (AblyException e) {
                this.log(e.getMessage());
            }
        }
    }

    public void broadcastToggleBaby(String uuid, boolean isBaby) {
        if (shouldReturn()) return;
        if (channel != null) {
            ToggleBabyPayload payload = new ToggleBabyPayload(uuid, isBaby);
            String jsonPayload = GSON.toJson(payload);
            try {
                channel.publish("toggle_baby", jsonPayload);
            } catch (AblyException e) {
                this.log(e.getMessage());
            }
        }
    }

    public void broadcastHeadPayload(String uuid, boolean onHead) {
        if (shouldReturn()) return;
        if (channel != null) {
            PutPetOnHeadPayload payload = new PutPetOnHeadPayload(uuid, onHead);
            String jsonPayload = GSON.toJson(payload);
            try {
                channel.publish("put_on_head", jsonPayload);
            } catch (AblyException e) {
                this.log(e.getMessage());
            }
        }
    }

    public void sayByeBye() {
        if (shouldReturn()) return;
        if (channel != null) {
            try {
                channel.publish("bye", Objects.requireNonNull(Minecraft.getInstance().player).getStringUUID());
            } catch (Exception e) {
                this.log(e.getMessage());
            }
        }
    }

    public boolean isMe(UUID uuid) {
        try {
            return Objects.requireNonNull(Minecraft.getInstance().player).getUUID().equals(uuid);
        } catch (NullPointerException e) {
            return false;
        }
    }

    public boolean isMe(String uuid) {
        return this.isMe(UUID.fromString(uuid));
    }

    public void log(String string, Object... optionals) {
        if (Central.get().devEnv) {
            String message2 = string;
            for (Object arg : optionals) {
                message2 = message2.replaceFirst("\\{}", String.valueOf(arg));
            }
            LOGGER.info(message2);
        }
    }

    public void log(Throwable e) {
        this.log("", e, e.getStackTrace());
    }

    protected boolean shouldReturn() {
        long time = System.currentTimeMillis();
        boolean shouldReturn = time - lastMessage < delay;
        if (channel == null) {
            lastMessage = time;
            return true;
        }
        lastMessage = time;
        return shouldReturn;
    }
}