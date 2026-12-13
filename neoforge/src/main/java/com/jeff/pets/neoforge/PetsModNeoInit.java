package com.jeff.pets.neoforge;

import com.jeff.pets.PetsInitializer;
import com.jeff.pets.PetsSounds;
import com.jeff.pets.client.Central;
import com.jeff.pets.client.PetsClientInitializer;
import com.jeff.pets.client.PetsConfigScreen;
import com.jeff.pets.client.api.Loader;
import com.jeff.pets.client.autoupdate.AutoUpdater;
import com.jeff.pets.client.network.PetsNetworked;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.commands.CommandBox;
import net.minecraft.commands.suggestions.CustomSuggestion;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.neoforged.accesstransformer.AccessTransformer;
import net.neoforged.accesstransformer.parser.Target;
import net.neoforged.accesstransformer.parser.Transformation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.EventBus;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLConstructModEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.event.lifecycle.ClientStartedEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.EntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.objectweb.asm.tree.MethodNode;

import java.lang.reflect.Field;
import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.mojang.text2speech.Narrator.LOGGER;

@Mod("pets_mod")
@EventBusSubscriber
public final class PetsModNeoInit {
    public PetsModNeoInit(ModContainer modContainer) {
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, (_, _) -> new InventoryScreen(Minecraft.getInstance().player));
    }

    @SubscribeEvent
    public static void onInit(FMLClientSetupEvent event) {
        Central.instantiate(new Loader() {
            @Override
            public Path configDir() {
                return Minecraft.getInstance().gameDirectory.toPath().resolve("config");
            }

            @Override
            public String build() {
                return ModList.get().getModContainerById("pets_mod").get().getModInfo().getVersion().toString();
            }

            @Override
            public Collection<String> modsInstalled() {
                return List.of();
            }

            @Override
            public boolean devEnv() {
                return !FMLEnvironment.isProduction();
            }
        });
        Central.get().onInitializeClient();
        AutoUpdater.onInitializeClient();
    }

    @SubscribeEvent
    public static void onRegisterEntities(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.ENTITY_TYPE)) {
            LOGGER.info("firing entity registry event");
            for (Field field : PetsInitializer.class.getDeclaredFields()) {
                try {
                    if (EntityType.class.isAssignableFrom(field.getType())) {
                        try {
                            EntityType type = (EntityType) field.get(null);
                            if (!event.getRegistry().containsKey(EntityType.getKey(type))) {
                                event.register(Registries.ENTITY_TYPE, EntityType.getKey(type), () -> type);
                            }
                        } catch (IllegalAccessException e) {
                            throw new RuntimeException(e);
                        }
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        } else if (event.getRegistry().equals(BuiltInClientRegistries.ENTITY_RENDERER)) {
            PetsClientInitializer.registerRenderers();
        } else if (event.getRegistryKey().equals(Registries.SOUND_EVENT)) {
            PetsSounds.initialize();
        }
    }

    @SubscribeEvent
    public static void onAttributeInit(EntityAttributeCreationEvent event) {
        PetsInitializer.onInitialize(event::put);
    }

    @SubscribeEvent
    public static void onKeyBindingInit(RegisterKeyMappingsEvent event) {
        PetsClientInitializer.createKeyBinding((keyMapping -> {
            event.register(keyMapping);
            return keyMapping;
        }));
    }

    @SubscribeEvent
    public static void onModelLayersInit(EntityRenderersEvent.RegisterLayerDefinitions event) {
        PetsClientInitializer.registerModelLayers((location, definition) -> event.registerLayerDefinition(location, definition::getLayerDefinition));
    }

    @SubscribeEvent
    public static void onInitCommands(RegisterClientCommandsEvent event) {
        Central.get().setupCommands(() -> (CommandDispatcher) event.getDispatcher());
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Central.createTickWatcher();
        PetsClientInitializer.createKeyBindingWatcher();
    }

    @SubscribeEvent
    public static void onClientStarted(ClientStartedEvent event) {
        Central.registerAddonConfigData();
        PetsClientInitializer.printAddons();
    }

    @SubscribeEvent
    public static void onPlayerJoin(ClientPlayerNetworkEvent.LoggingIn event) {
        AutoUpdater.onGameJoin();
        PetsNetworked.createConnectHandler();
    }

    @SubscribeEvent
    public static void onPlayerLeave(ClientPlayerNetworkEvent.LoggingIn event) {
        PetsNetworked.createDisconnectHandler();
    }

    @SubscribeEvent
    public static void onClientLevelChange(LevelEvent.Load event) {
        Central.createJoinHandler();
        PetsNetworked.createLevelChangeHandler();
    }
}
