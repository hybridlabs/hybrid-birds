package dev.hybridlabs.skies.client.model.entity.bird

import dev.hybridlabs.skies.Constants
import dev.hybridlabs.hapi.client.model.entity.skies.BaseFlyingAnimalEntityModel
import dev.hybridlabs.skies.entity.skies.DuckEntity

class DuckEntityModel : BaseFlyingAnimalEntityModel<DuckEntity>(Constants.MOD_ID, "duck")
