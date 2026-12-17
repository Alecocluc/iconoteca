package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SearchCheck: ImageVector
    get() {
        if (_SearchCheck != null) {
            return _SearchCheck!!
        }
        _SearchCheck = ImageVector.Builder(
            name = "SearchCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(357f, 388f)
                lineTo(436f, 309f)
                quadTo(445f, 300f, 457f, 300f)
                quadTo(469f, 300f, 478f, 309f)
                quadTo(487f, 318f, 487f, 330f)
                quadTo(487f, 342f, 478f, 351f)
                lineTo(379f, 451f)
                quadTo(370f, 460f, 358f, 460f)
                quadTo(346f, 460f, 337f, 451f)
                lineTo(282f, 397f)
                quadTo(273f, 389f, 273f, 376.5f)
                quadTo(273f, 364f, 282f, 355f)
                quadTo(291f, 346f, 303f, 346f)
                quadTo(315f, 346f, 324f, 355f)
                lineTo(357f, 388f)
                close()
                moveTo(378f, 631f)
                quadTo(270f, 631f, 195f, 556f)
                quadTo(120f, 481f, 120f, 375f)
                quadTo(120f, 269f, 195f, 194f)
                quadTo(270f, 119f, 377f, 119f)
                quadTo(483f, 119f, 557.5f, 194f)
                quadTo(632f, 269f, 632f, 375f)
                quadTo(632f, 418f, 618f, 458f)
                quadTo(604f, 498f, 576f, 533f)
                lineTo(818f, 773f)
                quadTo(827f, 782f, 827f, 795f)
                quadTo(827f, 808f, 818f, 817f)
                quadTo(809f, 826f, 796f, 826f)
                quadTo(783f, 826f, 774f, 817f)
                lineTo(533f, 576f)
                quadTo(503f, 602f, 463f, 616.5f)
                quadTo(423f, 631f, 378f, 631f)
                close()
                moveTo(377f, 571f)
                quadTo(458f, 571f, 515f, 513.5f)
                quadTo(572f, 456f, 572f, 375f)
                quadTo(572f, 294f, 515f, 236.5f)
                quadTo(458f, 179f, 377f, 179f)
                quadTo(295f, 179f, 237.5f, 236.5f)
                quadTo(180f, 294f, 180f, 375f)
                quadTo(180f, 456f, 237.5f, 513.5f)
                quadTo(295f, 571f, 377f, 571f)
                close()
            }
        }.build()
        return _SearchCheck!!
    }

@Suppress("ObjectPropertyName")
private var _SearchCheck: ImageVector? = null
