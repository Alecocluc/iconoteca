package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ExploreNearby: ImageVector
    get() {
        if (_ExploreNearby != null) {
            return _ExploreNearby!!
        }
        _ExploreNearby = ImageVector.Builder(
            name = "ExploreNearby",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(480f, 678f)
                quadTo(520f, 637f, 551.65f, 593.9f)
                quadTo(578.78f, 557.09f, 601.39f, 513.09f)
                quadTo(624f, 469.1f, 624f, 426f)
                quadTo(624f, 366f, 582f, 324f)
                quadTo(540f, 282f, 480f, 282f)
                quadTo(420f, 282f, 378f, 324f)
                quadTo(336f, 366f, 336f, 425.63f)
                quadTo(336f, 469f, 358.61f, 513.02f)
                quadTo(381.22f, 557.04f, 408.35f, 593.88f)
                quadTo(440f, 637f, 480f, 678f)
                close()
                moveTo(441.5f, 464.25f)
                quadTo(426f, 448.5f, 426f, 426f)
                quadTo(426f, 403.5f, 441.5f, 387.75f)
                quadTo(457f, 372f, 480f, 372f)
                quadTo(503f, 372f, 518.5f, 387.75f)
                quadTo(534f, 403.5f, 534f, 426f)
                quadTo(534f, 448.5f, 518.5f, 464.25f)
                quadTo(503f, 480f, 480f, 480f)
                quadTo(457f, 480f, 441.5f, 464.25f)
                close()
            }
        }.build()
        return _ExploreNearby!!
    }

@Suppress("ObjectPropertyName")
private var _ExploreNearby: ImageVector? = null
