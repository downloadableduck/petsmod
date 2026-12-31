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

package com.jeff.pets.client;

import com.jeff.pets.PetsInitializer;
import com.jeff.pets.client.api.KeyMappingRegistrar;
import com.jeff.pets.client.api.ModelLayerRegistrar;
import com.jeff.pets.client.rendering.aprilfools.angryghast.AngryGhastRenderer;
import com.jeff.pets.client.rendering.aprilfools.batato.BatatoModel;
import com.jeff.pets.client.rendering.aprilfools.batato.BatatoRenderer;
import com.jeff.pets.client.rendering.aprilfools.diamondchicken.DiamondChickenRenderer;
import com.jeff.pets.client.rendering.aprilfools.lovegolem.LoveGolemRenderer;
import com.jeff.pets.client.rendering.aprilfools.megaspud.MegaSpudModel;
import com.jeff.pets.client.rendering.aprilfools.megaspud.MegaSpudOuterLayer;
import com.jeff.pets.client.rendering.aprilfools.megaspud.MegaSpudRenderer;
import com.jeff.pets.client.rendering.aprilfools.mooncow.LegacyCowModel;
import com.jeff.pets.client.rendering.aprilfools.mooncow.MoonCowRenderer;
import com.jeff.pets.client.rendering.aprilfools.nerdcreeper.NerdCreeperRenderer;
import com.jeff.pets.client.rendering.aprilfools.pinkwither.PinkWitherRenderer;
import com.jeff.pets.client.rendering.aprilfools.plaguewhale.PlaguewhaleRenderer;
import com.jeff.pets.client.rendering.aprilfools.poisonouspotatozombie.PoisonousPotatoZombieRenderer;
import com.jeff.pets.client.rendering.aprilfools.potatohusk.PotatoHuskRenderer;
import com.jeff.pets.client.rendering.aprilfools.raytracing.RayTracingRenderer;
import com.jeff.pets.client.rendering.aprilfools.redstonebug.RedstoneBugRenderer;
import com.jeff.pets.client.rendering.aprilfools.smilingcreeper.SmilingCreeperRenderer;
import com.jeff.pets.client.rendering.aprilfools.toxifin.ToxifinRenderer;
import com.jeff.pets.client.rendering.aprilfools.toxifin.ToxifinSlabModel;
import com.jeff.pets.client.rendering.aprilfools.traitor.TraitorRenderer;
import com.jeff.pets.client.rendering.custom.aprilfools.head.HeadModel;
import com.jeff.pets.client.rendering.custom.aprilfools.head.HeadRenderer;
import com.jeff.pets.client.rendering.custom.aquatic.dumbo_octopus.DumboOctopusModel;
import com.jeff.pets.client.rendering.custom.aquatic.dumbo_octopus.DumboOctopusRenderer;
import com.jeff.pets.client.rendering.custom.aquatic.koi.KoiModel;
import com.jeff.pets.client.rendering.custom.aquatic.koi.KoiRenderer;
import com.jeff.pets.client.rendering.custom.aquatic.stingray.StingrayModel;
import com.jeff.pets.client.rendering.custom.aquatic.stingray.StingrayRenderer;
import com.jeff.pets.client.rendering.custom.first.duck.DuckModel;
import com.jeff.pets.client.rendering.custom.first.duck.DuckRenderer;
import com.jeff.pets.client.rendering.custom.first.penguin.PenguinModel;
import com.jeff.pets.client.rendering.custom.first.penguin.PenguinRenderer;
import com.jeff.pets.client.rendering.custom.first.racoon.RacoonModel;
import com.jeff.pets.client.rendering.custom.first.racoon.RacoonRenderer;
import com.jeff.pets.client.rendering.hats.*;
import com.jeff.pets.client.rendering.vanilla.allay.ClientAllayRenderer;
import com.jeff.pets.client.rendering.vanilla.armadillo.ClientArmadilloRenderer;
import com.jeff.pets.client.rendering.vanilla.axolotl.ClientAxolotlRenderer;
import com.jeff.pets.client.rendering.vanilla.bat.ClientBatRenderer;
import com.jeff.pets.client.rendering.vanilla.bee.ClientBeeRenderer;
import com.jeff.pets.client.rendering.vanilla.blaze.ClientBlazeRenderer;
import com.jeff.pets.client.rendering.vanilla.bogged.ClientBoggedRenderer;
import com.jeff.pets.client.rendering.vanilla.breeze.ClientBreezeRenderer;
import com.jeff.pets.client.rendering.vanilla.camel.ClientCamelRenderer;
import com.jeff.pets.client.rendering.vanilla.cat.ClientCatRenderer;
import com.jeff.pets.client.rendering.vanilla.cavespider.ClientCaveSpiderModel;
import com.jeff.pets.client.rendering.vanilla.cavespider.ClientCaveSpiderRenderer;
import com.jeff.pets.client.rendering.vanilla.chicken.ClientChickenModel;
import com.jeff.pets.client.rendering.vanilla.chicken.ClientChickenRenderer;
import com.jeff.pets.client.rendering.vanilla.cod.ClientCodRenderer;
import com.jeff.pets.client.rendering.vanilla.coppergolem.ClientCopperGolemRenderer;
import com.jeff.pets.client.rendering.vanilla.cow.ClientCowModel;
import com.jeff.pets.client.rendering.vanilla.cow.ClientCowRenderer;
import com.jeff.pets.client.rendering.vanilla.creaking.ClientCreakingRenderer;
import com.jeff.pets.client.rendering.vanilla.creeper.ClientCreeperRenderer;
import com.jeff.pets.client.rendering.vanilla.dolphin.ClientDolphinRenderer;
import com.jeff.pets.client.rendering.vanilla.donkey.ClientDonkeyRenderer;
import com.jeff.pets.client.rendering.vanilla.drowned.ClientDrownedRenderer;
import com.jeff.pets.client.rendering.vanilla.elderguardian.ClientElderGuardianRenderer;
import com.jeff.pets.client.rendering.vanilla.enderdragon.ClientEnderDragonRenderer;
import com.jeff.pets.client.rendering.vanilla.enderman.ClientEndermanRenderer;
import com.jeff.pets.client.rendering.vanilla.endermite.ClientEndermiteRenderer;
import com.jeff.pets.client.rendering.vanilla.evoker.ClientEvokerModel;
import com.jeff.pets.client.rendering.vanilla.evoker.ClientEvokerRenderer;
import com.jeff.pets.client.rendering.vanilla.fox.ClientFoxModel;
import com.jeff.pets.client.rendering.vanilla.fox.ClientFoxRenderer;
import com.jeff.pets.client.rendering.vanilla.frog.ClientFrogRenderer;
import com.jeff.pets.client.rendering.vanilla.frostbite.ClientFrostbiteRenderer;
import com.jeff.pets.client.rendering.vanilla.ghast.ClientGhastRenderer;
import com.jeff.pets.client.rendering.vanilla.goat.ClientGoatModel;
import com.jeff.pets.client.rendering.vanilla.goat.ClientGoatRenderer;
import com.jeff.pets.client.rendering.vanilla.guardian.ClientGuardianRenderer;
import com.jeff.pets.client.rendering.vanilla.happyghast.ClientHappyGhastRenderer;
import com.jeff.pets.client.rendering.vanilla.hoglin.ClientHoglinModel;
import com.jeff.pets.client.rendering.vanilla.hoglin.ClientHoglinRenderer;
import com.jeff.pets.client.rendering.vanilla.horse.ClientHorseRenderer;
import com.jeff.pets.client.rendering.vanilla.husk.ClientHuskRenderer;
import com.jeff.pets.client.rendering.vanilla.irongolem.ClientIronGolemRenderer;
import com.jeff.pets.client.rendering.vanilla.llama.ClientLlamaRenderer;
import com.jeff.pets.client.rendering.vanilla.magmacube.ClientMagmaCubeRenderer;
import com.jeff.pets.client.rendering.vanilla.mooshroom.ClientMooshroomRenderer;
import com.jeff.pets.client.rendering.vanilla.nautilus.ClientNautilusRenderer;
import com.jeff.pets.client.rendering.vanilla.panda.ClientPandaRenderer;
import com.jeff.pets.client.rendering.vanilla.parched.ClientParchedRenderer;
import com.jeff.pets.client.rendering.vanilla.parrot.ClientParrotRenderer;
import com.jeff.pets.client.rendering.vanilla.phantom.ClientPhantomRenderer;
import com.jeff.pets.client.rendering.vanilla.pig.ClientPigRenderer;
import com.jeff.pets.client.rendering.vanilla.piglin.ClientPiglinRenderer;
import com.jeff.pets.client.rendering.vanilla.pillager.ClientPillagerModel;
import com.jeff.pets.client.rendering.vanilla.pillager.ClientPillagerRenderer;
import com.jeff.pets.client.rendering.vanilla.polarbear.ClientPolarBearRenderer;
import com.jeff.pets.client.rendering.vanilla.pufferfish.ClientPufferFishRenderer;
import com.jeff.pets.client.rendering.vanilla.rabbit.ClientRabbitRenderer;
import com.jeff.pets.client.rendering.vanilla.ravager.ClientRavagerRenderer;
import com.jeff.pets.client.rendering.vanilla.salmon.ClientSalmonModel;
import com.jeff.pets.client.rendering.vanilla.salmon.ClientSalmonRenderer;
import com.jeff.pets.client.rendering.vanilla.sheep.ClientSheepModel;
import com.jeff.pets.client.rendering.vanilla.sheep.ClientSheepRenderer;
import com.jeff.pets.client.rendering.vanilla.sheep.ClientSheepWoolLayer;
import com.jeff.pets.client.rendering.vanilla.shulker.ClientShulkerRenderer;
import com.jeff.pets.client.rendering.vanilla.silverfish.ClientSilverfishRenderer;
import com.jeff.pets.client.rendering.vanilla.skeleton.ClientSkeletonRenderer;
import com.jeff.pets.client.rendering.vanilla.slime.ClientSlimeRenderer;
import com.jeff.pets.client.rendering.vanilla.sniffer.ClientSnifferRenderer;
import com.jeff.pets.client.rendering.vanilla.snowgolem.ClientSnowGolemRenderer;
import com.jeff.pets.client.rendering.vanilla.spider.ClientSpiderRenderer;
import com.jeff.pets.client.rendering.vanilla.squid.ClientSquidRenderer;
import com.jeff.pets.client.rendering.vanilla.stray.ClientStrayRenderer;
import com.jeff.pets.client.rendering.vanilla.strider.ClientStriderRenderer;
import com.jeff.pets.client.rendering.vanilla.sulfur_cube.ClientSulfurCubeRenderer;
import com.jeff.pets.client.rendering.vanilla.tadpole.ClientTadpoleRenderer;
import com.jeff.pets.client.rendering.vanilla.turtle.ClientTurtleRenderer;
import com.jeff.pets.client.rendering.vanilla.vex.ClientVexRenderer;
import com.jeff.pets.client.rendering.vanilla.villager.ClientVillagerRenderer;
import com.jeff.pets.client.rendering.vanilla.vindicator.ClientVindicatorRenderer;
import com.jeff.pets.client.rendering.vanilla.wanderingtrader.ClientWanderingTraderRenderer;
import com.jeff.pets.client.rendering.vanilla.warden.ClientWardenRenderer;
import com.jeff.pets.client.rendering.vanilla.witch.ClientWitchRenderer;
import com.jeff.pets.client.rendering.vanilla.wither.ClientWitherRenderer;
import com.jeff.pets.client.rendering.vanilla.witherskeleton.ClientWitherSkeletonRenderer;
import com.jeff.pets.client.rendering.vanilla.wolf.ClientWolfRenderer;
import com.jeff.pets.client.rendering.vanilla.zombie.ClientZombieRenderer;
import com.jeff.pets.client.rendering.vanilla.zombievillager.ClientZombieVillagerModel;
import com.jeff.pets.client.rendering.vanilla.zombievillager.ClientZombieVillagerRenderer;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ambient.BatModel;
import net.minecraft.client.model.animal.allay.AllayModel;
import net.minecraft.client.model.animal.armadillo.AdultArmadilloModel;
import net.minecraft.client.model.animal.axolotl.AdultAxolotlModel;
import net.minecraft.client.model.animal.bee.AdultBeeModel;
import net.minecraft.client.model.animal.camel.AdultCamelModel;
import net.minecraft.client.model.animal.dolphin.DolphinModel;
import net.minecraft.client.model.animal.fish.CodModel;
import net.minecraft.client.model.animal.fish.PufferfishBigModel;
import net.minecraft.client.model.animal.frog.FrogModel;
import net.minecraft.client.model.animal.frog.TadpoleModel;
import net.minecraft.client.model.animal.golem.CopperGolemModel;
import net.minecraft.client.model.animal.golem.IronGolemModel;
import net.minecraft.client.model.animal.golem.SnowGolemModel;
import net.minecraft.client.model.animal.nautilus.NautilusModel;
import net.minecraft.client.model.animal.panda.PandaModel;
import net.minecraft.client.model.animal.parrot.ParrotModel;
import net.minecraft.client.model.animal.sniffer.SnifferModel;
import net.minecraft.client.model.animal.squid.SquidModel;
import net.minecraft.client.model.animal.turtle.AdultTurtleModel;
import net.minecraft.client.model.monster.blaze.BlazeModel;
import net.minecraft.client.model.monster.breeze.BreezeModel;
import net.minecraft.client.model.monster.creaking.CreakingModel;
import net.minecraft.client.model.monster.dragon.EnderDragonModel;
import net.minecraft.client.model.monster.enderman.EndermanModel;
import net.minecraft.client.model.monster.endermite.EndermiteModel;
import net.minecraft.client.model.monster.ghast.GhastModel;
import net.minecraft.client.model.monster.guardian.GuardianModel;
import net.minecraft.client.model.monster.phantom.PhantomModel;
import net.minecraft.client.model.monster.ravager.RavagerModel;
import net.minecraft.client.model.monster.shulker.ShulkerModel;
import net.minecraft.client.model.monster.silverfish.SilverfishModel;
import net.minecraft.client.model.monster.skeleton.BoggedModel;
import net.minecraft.client.model.monster.skeleton.SkeletonModel;
import net.minecraft.client.model.monster.slime.MagmaCubeModel;
import net.minecraft.client.model.monster.slime.SlimeModel;
import net.minecraft.client.model.monster.slime.SulfurCubeModel;
import net.minecraft.client.model.monster.spider.SpiderModel;
import net.minecraft.client.model.monster.strider.AdultStriderModel;
import net.minecraft.client.model.monster.vex.VexModel;
import net.minecraft.client.model.monster.warden.WardenModel;
import net.minecraft.client.model.monster.witch.WitchModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

import java.util.ArrayList;
import java.util.List;

import static com.jeff.pets.PetsInitializer.LOGGER;

/**
 * Another {@code initializer} class. This class does a couple of things:
 * <p> - Assigns renderers to the entities defined in {@link PetsInitializer}
 * <p> - Bakes models into the layers
 * <p> - Creates the keybind to open the config screen, by default {@code p}
 * <p> Suppresses: Deprecation warnings, as {@link EntityRenderers} is marked as
 * {@code deprecated}. I will likely have to find a suitable replacement sometime, but for now,
 * suppressing the warnings will work.
 *
 * @see PetsInitializer
 * @see Central
 */
public class PetsClientInitializer {

    public static final List<String> ADDONS = new ArrayList<>();
    public static KeyMapping keyMapping;

    /**
     * Misc rendering stuff
     */

    public static void registerRenderers() {
        registerRenderer(PetsInitializer.HEAD, HeadRenderer::new);
        registerRenderer(PetsInitializer.DUCK, DuckRenderer::new);
        registerRenderer(PetsInitializer.RACOON, RacoonRenderer::new);
        registerRenderer(PetsInitializer.PENGUIN, PenguinRenderer::new);
        registerRenderer(PetsInitializer.SHEEP, ClientSheepRenderer::new);
        registerRenderer(PetsInitializer.CAT, ClientCatRenderer::new);
        registerRenderer(PetsInitializer.ALLAY, ClientAllayRenderer::new);
        registerRenderer(PetsInitializer.ARMADILLO, ClientArmadilloRenderer::new);
        registerRenderer(PetsInitializer.AXOLOTL, ClientAxolotlRenderer::new);
        registerRenderer(PetsInitializer.BAT, ClientBatRenderer::new);
        registerRenderer(PetsInitializer.CAMEL, ClientCamelRenderer::new);
        registerRenderer(PetsInitializer.CHICKEN, ClientChickenRenderer::new);
        registerRenderer(PetsInitializer.COD, ClientCodRenderer::new);
        registerRenderer(PetsInitializer.COPPER_GOLEM, ClientCopperGolemRenderer::new);
        registerRenderer(PetsInitializer.COW, ClientCowRenderer::new);
        registerRenderer(PetsInitializer.DONKEY, ClientDonkeyRenderer::new);
        registerRenderer(PetsInitializer.FROG, ClientFrogRenderer::new);
        registerRenderer(PetsInitializer.HORSE, ClientHorseRenderer::new);
        registerRenderer(PetsInitializer.MOOSHROOM, ClientMooshroomRenderer::new);
        registerRenderer(PetsInitializer.PARROT, ClientParrotRenderer::new);
        registerRenderer(PetsInitializer.PIG, ClientPigRenderer::new);
        registerRenderer(PetsInitializer.RABBIT, ClientRabbitRenderer::new);
        registerRenderer(PetsInitializer.SALMON, ClientSalmonRenderer::new);
        registerRenderer(PetsInitializer.SNIFFER, ClientSnifferRenderer::new);
        registerRenderer(PetsInitializer.SNOW_GOLEM, ClientSnowGolemRenderer::new);
        registerRenderer(PetsInitializer.SQUID, ClientSquidRenderer::new);
        registerRenderer(PetsInitializer.STRIDER, ClientStriderRenderer::new);
        registerRenderer(PetsInitializer.TADPOLE, ClientTadpoleRenderer::new);
        registerRenderer(PetsInitializer.TURTLE, ClientTurtleRenderer::new);
        registerRenderer(PetsInitializer.VILLAGER, ClientVillagerRenderer::new);
        registerRenderer(PetsInitializer.WANDERING_TRADER, ClientWanderingTraderRenderer::new);
        registerRenderer(PetsInitializer.BEE, ClientBeeRenderer::new);
        registerRenderer(PetsInitializer.CAVE_SPIDER, ClientCaveSpiderRenderer::new);
        registerRenderer(PetsInitializer.DOLPHIN, ClientDolphinRenderer::new);
        registerRenderer(PetsInitializer.ENDERMAN, ClientEndermanRenderer::new);
        registerRenderer(PetsInitializer.FOX, ClientFoxRenderer::new);
        registerRenderer(PetsInitializer.GOAT, ClientGoatRenderer::new);
        registerRenderer(PetsInitializer.IRON_GOLEM, ClientIronGolemRenderer::new);
        registerRenderer(PetsInitializer.LLAMA, ClientLlamaRenderer::new);
        registerRenderer(PetsInitializer.NAUTILUS, ClientNautilusRenderer::new);
        registerRenderer(PetsInitializer.PANDA, ClientPandaRenderer::new);
        registerRenderer(PetsInitializer.PIGLIN, ClientPiglinRenderer::new);
        registerRenderer(PetsInitializer.POLAR_BEAR, ClientPolarBearRenderer::new);
        registerRenderer(PetsInitializer.PUFFERFISH, ClientPufferFishRenderer::new);
        registerRenderer(PetsInitializer.SPIDER, ClientSpiderRenderer::new);
        registerRenderer(PetsInitializer.WOLF, ClientWolfRenderer::new);
        registerRenderer(PetsInitializer.ELDER_GUARDIAN_COOKIE, ClientElderGuardianRenderer::new);
        registerRenderer(PetsInitializer.HAPPY_GHAST, ClientHappyGhastRenderer::new);
        registerRenderer(PetsInitializer.BLAZE, ClientBlazeRenderer::new);
        registerRenderer(PetsInitializer.BOGGED, ClientBoggedRenderer::new);
        registerRenderer(PetsInitializer.BREEZE, ClientBreezeRenderer::new);
        registerRenderer(PetsInitializer.CREAKING, ClientCreakingRenderer::new);
        registerRenderer(PetsInitializer.CREEPER, ClientCreeperRenderer::new);
        registerRenderer(PetsInitializer.DROWNED, ClientDrownedRenderer::new);
        registerRenderer(PetsInitializer.ENDERMITE, ClientEndermiteRenderer::new);
        registerRenderer(PetsInitializer.EVOKER, ClientEvokerRenderer::new);
        registerRenderer(PetsInitializer.GHAST, ClientGhastRenderer::new);
        registerRenderer(PetsInitializer.GUARDIAN, ClientGuardianRenderer::new);
        registerRenderer(PetsInitializer.HOGLIN, ClientHoglinRenderer::new);
        registerRenderer(PetsInitializer.HUSK, ClientHuskRenderer::new);
        registerRenderer(PetsInitializer.MAGMA_CUBE, ClientMagmaCubeRenderer::new);
        registerRenderer(PetsInitializer.PARCHED, ClientParchedRenderer::new);
        registerRenderer(PetsInitializer.PHANTOM, ClientPhantomRenderer::new);
        registerRenderer(PetsInitializer.PILLAGER, ClientPillagerRenderer::new);
        registerRenderer(PetsInitializer.RAVAGER, ClientRavagerRenderer::new);
        registerRenderer(PetsInitializer.SHULKER, ClientShulkerRenderer::new);
        registerRenderer(PetsInitializer.SILVERFISH, ClientSilverfishRenderer::new);
        registerRenderer(PetsInitializer.SKELETON, ClientSkeletonRenderer::new);
        registerRenderer(PetsInitializer.SLIME, ClientSlimeRenderer::new);
        registerRenderer(PetsInitializer.STRAY, ClientStrayRenderer::new);
        registerRenderer(PetsInitializer.VEX, ClientVexRenderer::new);
        registerRenderer(PetsInitializer.VINDICATOR, ClientVindicatorRenderer::new);
        registerRenderer(PetsInitializer.WARDEN, ClientWardenRenderer::new);
        registerRenderer(PetsInitializer.WITCH, ClientWitchRenderer::new);
        registerRenderer(PetsInitializer.WITHER_SKELETON, ClientWitherSkeletonRenderer::new);
        registerRenderer(PetsInitializer.ZOMBIE, ClientZombieRenderer::new);
        registerRenderer(PetsInitializer.ZOMBIE_VILLAGER, ClientZombieVillagerRenderer::new);
        registerRenderer(PetsInitializer.ENDER_DRAGON, ClientEnderDragonRenderer::new);
        registerRenderer(PetsInitializer.WITHER, ClientWitherRenderer::new);
        registerRenderer(PetsInitializer.ANGRY_GHAST, AngryGhastRenderer::new);
        registerRenderer(PetsInitializer.BATATO, BatatoRenderer::new);
        registerRenderer(PetsInitializer.DIAMOND_CHICKEN, DiamondChickenRenderer::new);
        registerRenderer(PetsInitializer.LOVE_GOLEM, LoveGolemRenderer::new);
        registerRenderer(PetsInitializer.MEGA_SPUD, MegaSpudRenderer::new);
        registerRenderer(PetsInitializer.MOON_COW, MoonCowRenderer::new);
        registerRenderer(PetsInitializer.NERD_CREEPER, NerdCreeperRenderer::new);
        registerRenderer(PetsInitializer.PINK_WITHER, PinkWitherRenderer::new);
        registerRenderer(PetsInitializer.PLAGUEWHALE_SLAB, PlaguewhaleRenderer::new);
        registerRenderer(PetsInitializer.POISONOUS_POTATO_ZOMBIE, PoisonousPotatoZombieRenderer::new);
        registerRenderer(PetsInitializer.POTATO_HUSK, PotatoHuskRenderer::new);
        registerRenderer(PetsInitializer.RAY_TRACING, RayTracingRenderer::new);
        registerRenderer(PetsInitializer.REDSTONE_BUG, RedstoneBugRenderer::new);
        registerRenderer(PetsInitializer.SMILING_CREEPER, SmilingCreeperRenderer::new);
        registerRenderer(PetsInitializer.TOXIFIN_SLAB, ToxifinRenderer::new);
        registerRenderer(PetsInitializer.TRAITOR, TraitorRenderer::new);
        registerRenderer(PetsInitializer.DUMBO_OCTOPUS, DumboOctopusRenderer::new);
        registerRenderer(PetsInitializer.KOI, KoiRenderer::new);
        registerRenderer(PetsInitializer.STINGRAY, StingrayRenderer::new);
        registerRenderer(PetsInitializer.SULFUR_CUBE, ClientSulfurCubeRenderer::new);
        registerRenderer(PetsInitializer.FROSTBITE, ClientFrostbiteRenderer::new);
    }

    public static void registerModelLayers(ModelLayerRegistrar registrar) {

        registrar.registerModelLayer(HeadModel.LAYER_LOCATION, HeadModel::getTexturedModelData);
        registrar.registerModelLayer(RacoonRenderer.RACOON_LOCATION, RacoonModel::getTexturedModelData);
        registrar.registerModelLayer(DuckModel.LAYER_LOCATION, DuckModel::getTexturedModelData);
        registrar.registerModelLayer(PenguinModel.PENGUIN_LOCATION, PenguinModel::getTexturedModelData);
        registrar.registerModelLayer(ClientSheepRenderer.SHEEP_LOCATION, ClientSheepModel::createBodyLayer);
        registrar.registerModelLayer(ClientSheepWoolLayer.SHEEP_WOOL_LOCATION, ClientSheepModel::createBodyLayer);
        registrar.registerModelLayer(ClientCatRenderer.CAT_LOCATION, ClientCatRenderer::createCatBodyLayer);
        registrar.registerModelLayer(ClientAllayRenderer.ALLAY_TEXTURE, AllayModel::createBodyLayer);
        registrar.registerModelLayer(ClientArmadilloRenderer.ARMADILLO_LOCATION, AdultArmadilloModel::createBodyLayer);
        registrar.registerModelLayer(ClientAxolotlRenderer.AXOLOTL_LOCATION, AdultAxolotlModel::createBodyLayer);
        registrar.registerModelLayer(ClientBatRenderer.BAT_LOCATION, BatModel::createBodyLayer);
        registrar.registerModelLayer(ClientCamelRenderer.CAMEL_LOCATION, AdultCamelModel::createBodyLayer);
        registrar.registerModelLayer(ClientChickenRenderer.CHICKEN_LOCATION, ClientChickenModel::createBodyLayer);
        registrar.registerModelLayer(ClientCodRenderer.COD_LOCATION, CodModel::createBodyLayer);
        registrar.registerModelLayer(ClientCopperGolemRenderer.COPPER_GOLEM_LOCATION, CopperGolemModel::createBodyLayer);
        registrar.registerModelLayer(ClientCowRenderer.COW_LOCATION, ClientCowModel::createBodyLayer);
        registrar.registerModelLayer(ClientDonkeyRenderer.DONKEY_LOCATION, ClientDonkeyRenderer::createBodyLayer);
        registrar.registerModelLayer(ClientFrogRenderer.FROG_LOCATION, FrogModel::createBodyLayer);
        registrar.registerModelLayer(ClientHorseRenderer.HORSE_LOCATION, ClientHorseRenderer::createBaseHorseLayer);
        registrar.registerModelLayer(ClientMooshroomRenderer.MOOSHROOM_LOCATION, ClientCowModel::createBodyLayer);
        registrar.registerModelLayer(ClientParrotRenderer.PARROT_LOCATION, ParrotModel::createBodyLayer);
        registrar.registerModelLayer(ClientPigRenderer.PIG_LOCATION, ClientPigRenderer::createBasePigModel);
        registrar.registerModelLayer(ClientRabbitRenderer.RABBIT_LOCATION, ClientRabbitRenderer::createBaseRabbitLayer);
        registrar.registerModelLayer(ClientSalmonRenderer.SALMON_LOCATION, ClientSalmonModel::getTexturedModelData);
        registrar.registerModelLayer(ClientSnifferRenderer.SNIFFER_LOCATION, SnifferModel::createBodyLayer);
        registrar.registerModelLayer(ClientSnowGolemRenderer.SNOW_GOLEM, SnowGolemModel::createBodyLayer);
        registrar.registerModelLayer(ClientSquidRenderer.SQUID_LOCATION, SquidModel::createBodyLayer);
        registrar.registerModelLayer(ClientStriderRenderer.STRIDER_LOCATION, AdultStriderModel::createBodyLayer);
        registrar.registerModelLayer(ClientTadpoleRenderer.TADPOLE_LOCATION, TadpoleModel::createBodyLayer);
        registrar.registerModelLayer(ClientTurtleRenderer.TURTLE_LOCATION, AdultTurtleModel::createBodyLayer);
        registrar.registerModelLayer(ClientVillagerRenderer.VILLAGER_LOCATION, ClientVillagerRenderer::createBaseVillagerLayer);
        registrar.registerModelLayer(ClientWanderingTraderRenderer.WANDERING_TRADER_LOCATION, ClientVillagerRenderer::createBaseVillagerLayer);
        registrar.registerModelLayer(ClientBeeRenderer.BEE_LOCATION, AdultBeeModel::createBodyLayer);
        registrar.registerModelLayer(ClientCaveSpiderRenderer.CAVE_SPIDER_LOCATION, ClientCaveSpiderModel::createBodyLayer);
        registrar.registerModelLayer(ClientDolphinRenderer.DOLPHIN_LOCATION, DolphinModel::createBodyLayer);
        registrar.registerModelLayer(ClientEndermanRenderer.ENDERMAN_LOCATION, EndermanModel::createBodyLayer);
        registrar.registerModelLayer(ClientFoxRenderer.FOX_LOCATION, ClientFoxModel::createBodyLayer);
        registrar.registerModelLayer(ClientGoatRenderer.GOAT_LOCATION, ClientGoatModel::createBodyLayer);
        registrar.registerModelLayer(ClientIronGolemRenderer.IRON_GOLEM_LOCATION, IronGolemModel::createBodyLayer);
        registrar.registerModelLayer(ClientLlamaRenderer.LLAMA_LOCATION, ClientLlamaRenderer::createLlamaLayer);
        registrar.registerModelLayer(ClientNautilusRenderer.NAUTILUS_LOCATION, NautilusModel::createBodyLayer);
        registrar.registerModelLayer(ClientPandaRenderer.PANDA_LOCAITON, PandaModel::createBodyLayer);
        registrar.registerModelLayer(ClientPiglinRenderer.PIGLIN_LOCATION, ClientPiglinRenderer::createBodyLayer);
        registrar.registerModelLayer(ClientPolarBearRenderer.POLAR_BEAR_LOCATION, ClientPolarBearRenderer::createBodyLayer);
        registrar.registerModelLayer(ClientPufferFishRenderer.PUFFERFISH_LOCATION, PufferfishBigModel::createBodyLayer);
        registrar.registerModelLayer(ClientSpiderRenderer.SPIDER_LOCATION, SpiderModel::createSpiderBodyLayer);
        registrar.registerModelLayer(ClientWolfRenderer.WOLF_LOCATION, ClientWolfRenderer::createBodyLayer);
        registrar.registerModelLayer(ClientElderGuardianRenderer.ELDER_GUARDIAN_LOCATION, GuardianModel::createBodyLayer);
        registrar.registerModelLayer(ClientHappyGhastRenderer.GHAST_LOCATION, ClientHappyGhastRenderer::createGhastBodyLayer);
        registrar.registerModelLayer(ClientBlazeRenderer.BLAZE_LOCATION, BlazeModel::createBodyLayer);
        registrar.registerModelLayer(ClientBoggedRenderer.BOGGED_LOCATION, BoggedModel::createBodyLayer);
        registrar.registerModelLayer(ClientBreezeRenderer.BREEZE_LOCATION, BreezeModel::createBodyLayer);
        registrar.registerModelLayer(ClientCreakingRenderer.CREAKING_LOCATION, CreakingModel::createBodyLayer);
        registrar.registerModelLayer(ClientCreeperRenderer.CREEPER_LOCATION, ClientCreeperRenderer::createBaseCreeperLayer);
        registrar.registerModelLayer(ClientDrownedRenderer.DROWNED_LOCATION, ClientDrownedRenderer::createBaseDrownedLayer);
        registrar.registerModelLayer(ClientEndermiteRenderer.ENDERMITE_LOCATION, EndermiteModel::createBodyLayer);
        registrar.registerModelLayer(ClientEvokerRenderer.EVOKER_LOCATION, ClientEvokerModel::createBodyLayer);
        registrar.registerModelLayer(ClientGhastRenderer.GHAST_LOCATION, GhastModel::createBodyLayer);
        registrar.registerModelLayer(ClientGuardianRenderer.GUARDIAN_LOCATION, GuardianModel::createBodyLayer);
        registrar.registerModelLayer(ClientHoglinRenderer.HOGLIN_LOCATION, ClientHoglinModel::createBodyLayer);
        registrar.registerModelLayer(ClientHuskRenderer.HUSK_LOCATION, ClientZombieRenderer::createBaseZombieLayer);
        registrar.registerModelLayer(ClientMagmaCubeRenderer.MAGMA_CUBE_LOCATION, MagmaCubeModel::createBodyLayer);
        registrar.registerModelLayer(ClientParchedRenderer.PARCHED_LOCATION, SkeletonModel::createBodyLayer);
        registrar.registerModelLayer(ClientPhantomRenderer.PHANTOM_LOCATION, PhantomModel::createBodyLayer);
        registrar.registerModelLayer(ClientPillagerRenderer.PILLAGER_LOCATION, ClientPillagerModel::createBodyLayer);
        registrar.registerModelLayer(ClientRavagerRenderer.RAVAGER_LOCATION, RavagerModel::createBodyLayer);
        registrar.registerModelLayer(ClientShulkerRenderer.SHULKER_LOCATION, ShulkerModel::createBodyLayer);
        registrar.registerModelLayer(ClientSilverfishRenderer.SILVERFISH_LOCATION, SilverfishModel::createBodyLayer);
        registrar.registerModelLayer(ClientSkeletonRenderer.SKELETON_LOCATION, SkeletonModel::createBodyLayer);
        registrar.registerModelLayer(ClientSlimeRenderer.SLIME_LOCATION, SlimeModel::createInnerBodyLayer);
        registrar.registerModelLayer(ClientStrayRenderer.STRAY_LOCATION, SkeletonModel::createBodyLayer);
        registrar.registerModelLayer(ClientVexRenderer.VEX_LOCATION, VexModel::createBodyLayer);
        registrar.registerModelLayer(ClientVindicatorRenderer.VINDICATOR_LOCATION, ClientEvokerModel::createBodyLayer);
        registrar.registerModelLayer(ClientWardenRenderer.WARDEN_LOCATION, WardenModel::createBodyLayer);
        registrar.registerModelLayer(ClientWitchRenderer.WITCH_LOCATION, WitchModel::createBodyLayer);
        registrar.registerModelLayer(ClientWitherSkeletonRenderer.WITHER_SKELETON_LOCATION, SkeletonModel::createBodyLayer);
        registrar.registerModelLayer(ClientZombieRenderer.ZOMBIE_LOCATION, ClientZombieRenderer::createBaseZombieLayer);
        registrar.registerModelLayer(ClientZombieVillagerRenderer.ZOMBIE_VILLAGER_LOCATION, ClientZombieVillagerModel::createBodyLayer);
        registrar.registerModelLayer(ClientEnderDragonRenderer.ENDER_DRAGON_LOCATION, EnderDragonModel::createBodyLayer);
        registrar.registerModelLayer(ClientWitherRenderer.WITHER_LOCATION, ClientWitherRenderer::createBaseWitherLayer);
        registrar.registerModelLayer(AngryGhastRenderer.ANGRY_GHAST_LOCATION, GhastModel::createBodyLayer);
        registrar.registerModelLayer(BatatoRenderer.BATATO_LOCAITON, BatatoModel::createBodyLayer);
        registrar.registerModelLayer(DiamondChickenRenderer.DIAMOND_CHICKEN_LOCATION, ClientChickenModel::createBodyLayer);
        registrar.registerModelLayer(LoveGolemRenderer.LOVE_GOLEM_LOCATION, IronGolemModel::createBodyLayer);
        registrar.registerModelLayer(MegaSpudRenderer.MEGA_SPUD_LOCATION, MegaSpudModel::createInnerBodyLayer);
        registrar.registerModelLayer(MegaSpudOuterLayer.MEGA_SPUD_OUTER_LOCATION, MegaSpudModel::createOuterBodyLayer);
        registrar.registerModelLayer(MoonCowRenderer.MOON_COW_LOCATION, LegacyCowModel::createLegacyCowModel);
        registrar.registerModelLayer(NerdCreeperRenderer.NERD_CREEPER_LOCATION, ClientCreeperRenderer::createBaseCreeperLayer);
        registrar.registerModelLayer(PinkWitherRenderer.PINK_WITHER_LOCATION, ClientWitherRenderer::createBaseWitherLayer);
        registrar.registerModelLayer(PlaguewhaleRenderer.PLAGUEWHALE_LOCATION, ToxifinSlabModel::createBodyLayer);
        registrar.registerModelLayer(PoisonousPotatoZombieRenderer.POISONOUS_POTATO_ZOMBIE_LOCATION, ClientZombieRenderer::createBaseZombieLayer);
        registrar.registerModelLayer(PotatoHuskRenderer.POTATO_HUSK_LOCATION, ClientZombieRenderer::createBaseZombieLayer);
        registrar.registerModelLayer(RayTracingRenderer.RAY_TRACING_LOCATION, RayTracingRenderer::createBasePlayerBodyLayer);
        registrar.registerModelLayer(RedstoneBugRenderer.REDSTONE_BUG_LOCATION, SilverfishModel::createBodyLayer);
        registrar.registerModelLayer(SmilingCreeperRenderer.SMILING_CREEPER_LOCATION, ClientCreeperRenderer::createBaseCreeperLayer);
        registrar.registerModelLayer(ToxifinRenderer.TOXIFIN_LOCATION, ToxifinSlabModel::createBodyLayer);
        registrar.registerModelLayer(TraitorRenderer.TRAITOR_LOCATION, ClientEvokerModel::createBodyLayer);
        registrar.registerModelLayer(DumboOctopusRenderer.DUMBO_OCTOPUS_LOCATION, DumboOctopusModel::createBodyLayer);
        registrar.registerModelLayer(KoiRenderer.KOI_LOCATION, KoiModel::createBodyLayer);
        registrar.registerModelLayer(StingrayRenderer.STINGRAY_LOCATION, StingrayModel::createBodyLayer);
        registrar.registerModelLayer(ClientSulfurCubeRenderer.SULFUR_CUBE_LOCATION, SulfurCubeModel::createOuterBodyLayer);
        registrar.registerModelLayer(ClientFrostbiteRenderer.FROSTBITE_LOCATION, ClientZombieRenderer::createBaseZombieLayer);
        registrar.registerModelLayer(SantaHat.LAYER_LOCATION, SantaHat::createBodyLayer);
        registrar.registerModelLayer(SantaHatModel.LAYER_LOCATION, SantaHatModel::createBodyLayer);
        registrar.registerModelLayer(NewYearsHatThingyModel.LAYER_LOCATION, NewYearsHatThingyModel::createBodyLayer);
        registrar.registerModelLayer(BirthdayPartyHatModel.LAYER_LOCATION, BirthdayPartyHatModel::createBodyLayer);
        registrar.registerModelLayer(EggHatModel.LAYER_LOCATION, EggHatModel::createBodyLayer);
        registrar.registerModelLayer(TurkeyHatModel.LAYER_LOCATION, TurkeyHatModel::createBodyLayer);
        registrar.registerModelLayer(PumpkinHatModel.LAYER_LOCATION, PumpkinHatModel::createBodyLayer);
    }


    /**
     * Registers the key binding and an {@code END_CLIENT_TICK} event to check if the key
     * is pressed
     */
    public static void createKeyBinding(KeyMappingRegistrar registrar) {
        keyMapping = registrar.registerKeyBinding(new KeyMapping("petsmod.keymapping.description", InputConstants.KEY_P, new KeyMapping.Category(Identifier.fromNamespaceAndPath(PetsInitializer.MOD_ID, "petsmod.keymapping"))));
    }

    public static void createKeyBindingWatcher() {
        if (keyMapping != null && keyMapping.consumeClick())
            Minecraft.getInstance().gui.setScreen(new PetsConfigScreen());
    }

    public static void printAddons() {
        LOGGER.info("PetsMod addons loaded:{}", ADDONS);
    }

    public static <T extends Entity> void registerRenderer(EntityType<? extends T> type, EntityRendererProvider<T> provider) {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, type, provider);
    }
}