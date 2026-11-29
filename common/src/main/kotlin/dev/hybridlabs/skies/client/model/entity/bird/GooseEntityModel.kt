package dev.hybridlabs.skies.client.model.entity.bird

import dev.hybridlabs.skies.Constants
import dev.hybridlabs.skies.entity.bird.GooseEntity
import dev.hybridlabs.hapi.client.model.entity.flying.BaseFlyingAnimalEntityModel

class GooseEntityModel : BaseFlyingAnimalEntityModel<GooseEntity>(Constants.MOD_ID, "goose")