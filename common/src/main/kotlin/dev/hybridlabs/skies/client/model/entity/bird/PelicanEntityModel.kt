package dev.hybridlabs.skies.client.model.entity.bird

import dev.hybridlabs.hapi.client.model.entity.skies.BaseFlyingAnimalEntityModel
import dev.hybridlabs.skies.Constants
import dev.hybridlabs.skies.entity.skies.PelicanEntity
import net.minecraft.resources.ResourceLocation

class PelicanEntityModel : BaseFlyingAnimalEntityModel<PelicanEntity>(Constants.MOD_ID, "pelican") {
    override fun getModelResource(animatable: PelicanEntity): ResourceLocation {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "geo/entity/pelican/pelican.geo.json")
    }

    override fun getTextureResource(animatable: PelicanEntity): ResourceLocation {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "textures/entity/pelican/pelican.png")
    }

    override fun getAnimationResource(animatable: PelicanEntity): ResourceLocation {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "animations/entity/pelican/pelican.animation.json")
    }
}
