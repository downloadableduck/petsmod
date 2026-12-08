package com.jeff.pets.client.rendering.vanilla.frostbite;

import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.client.rendering.vanilla.zombie.ClientZombieModel;
import com.jeff.pets.mob.vanilla.hostile.ClientFrostbite;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.monster.zombie.ZombieModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.FrostbiteRenderer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

import static com.jeff.pets.PetsInitializer.MOD_ID;

public class ClientFrostbiteRenderer extends PetRenderer<ClientFrostbite, ZombieRenderState, ClientZombieModel> {

    public static final ModelLayerLocation FROSTBITE_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "clientfrostbite"), "main");

    public ClientFrostbiteRenderer(EntityRendererProvider.Context context) {
        super(context, new ClientZombieModel(context.bakeLayer(ModelLayers.FROSTBITE)), 0.75f);
    }

    @Override
    public Identifier getTextureLocation(ZombieRenderState state) {
        return Identifier.withDefaultNamespace("textures/entity/zombie/frostbite.png");
    }

    @Override
    public ZombieRenderState createRenderState() {
        return new ZombieRenderState();
    }
}
