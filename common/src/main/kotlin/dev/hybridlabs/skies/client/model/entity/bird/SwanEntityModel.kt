package dev.hybridlabs.skies.client.model.entity.bird

import dev.hybridlabs.skies.Constants
import dev.hybridlabs.skies.entity.bird.SwanEntity
import dev.hybridlabs.hapi.client.model.entity.flying.BaseFlyingAnimalEntityModel

class SwanEntityModel : BaseFlyingAnimalEntityModel<SwanEntity>(Constants.MOD_ID, "swan")