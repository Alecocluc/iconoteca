package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameButtonZr: ImageVector
    get() {
        if (_GameButtonZr != null) {
            return _GameButtonZr!!
        }
        _GameButtonZr = ImageVector.Builder(
            name = "GameButtonZr",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 160f)
                lineTo(880f, 646f)
                quadTo(880f, 711f, 835f, 755.5f)
                quadTo(790f, 800f, 727f, 800f)
                lineTo(233f, 800f)
                quadTo(169f, 800f, 124.5f, 755.5f)
                quadTo(80f, 711f, 80f, 646f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 646f)
                quadTo(140f, 685f, 167f, 712.5f)
                quadTo(194f, 740f, 233f, 740f)
                lineTo(727f, 740f)
                quadTo(765f, 740f, 792.5f, 712.5f)
                quadTo(820f, 685f, 820f, 646f)
                lineTo(820f, 220f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(820f, 220f)
                close()
                moveTo(260f, 623f)
                lineTo(453f, 623f)
                lineTo(453f, 577f)
                lineTo(319f, 577f)
                lineTo(450f, 382f)
                lineTo(450f, 342f)
                lineTo(261f, 342f)
                lineTo(261f, 388f)
                lineTo(390f, 388f)
                lineTo(260f, 583f)
                lineTo(260f, 623f)
                close()
                moveTo(510f, 623f)
                lineTo(560f, 623f)
                lineTo(560f, 514f)
                lineTo(603f, 514f)
                lineTo(667f, 623f)
                lineTo(725f, 623f)
                lineTo(648f, 499f)
                quadTo(674f, 488f, 687f, 470f)
                quadTo(700f, 452f, 700f, 426f)
                quadTo(700f, 385f, 674f, 363.5f)
                quadTo(648f, 342f, 597f, 342f)
                lineTo(510f, 342f)
                lineTo(510f, 623f)
                close()
                moveTo(560f, 470f)
                lineTo(560f, 387f)
                lineTo(595f, 387f)
                quadTo(621f, 387f, 635f, 398f)
                quadTo(649f, 409f, 649f, 429f)
                quadTo(649f, 449f, 634f, 459.5f)
                quadTo(619f, 470f, 590f, 470f)
                lineTo(560f, 470f)
                close()
            }
        }.build()
        return _GameButtonZr!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonZr: ImageVector? = null
