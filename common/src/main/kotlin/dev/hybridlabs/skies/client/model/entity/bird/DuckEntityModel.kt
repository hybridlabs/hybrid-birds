package dev.hybridlabs.skies.client.model.entity.bird

import dev.hybridlabs.skies.Constants
import dev.hybridlabs.skies.entity.bird.DuckEntity
import dev.hybridlabs.hapi.client.model.entity.flying.BaseFlyingAnimalEntityModel

class DuckEntityModel : BaseFlyingAnimalEntityModel<DuckEntity>(Constants.MOD_ID, "duck")