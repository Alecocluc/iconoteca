package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Nightlight: ImageVector
    get() {
        if (_Nightlight != null) {
            return _Nightlight!!
        }
        _Nightlight = ImageVector.Builder(
            name = "Nightlight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(593f, 880f)
                quadTo(504.89f, 880f, 426.44f, 847.5f)
                quadTo(348f, 815f, 288.43f, 759.59f)
                quadTo(228.86f, 704.18f, 194.43f, 629.97f)
                quadTo(160f, 555.75f, 160f, 471.87f)
                quadTo(160f, 388f, 194.5f, 313.5f)
                quadTo(229f, 239f, 288.5f, 183.5f)
                quadTo(348f, 128f, 426.44f, 95.5f)
                quadTo(504.89f, 63f, 593f, 63f)
                quadTo(640f, 63f, 681f, 73f)
                quadTo(722f, 83f, 760f, 100f)
                quadTo(670f, 164f, 614f, 260f)
                quadTo(558f, 356f, 558f, 471.5f)
                quadTo(558f, 587f, 614f, 683.5f)
                quadTo(670f, 780f, 760f, 843f)
                quadTo(722f, 860f, 681f, 870f)
                quadTo(640f, 880f, 593f, 880f)
                close()
                moveTo(593f, 820f)
                lineTo(619.42f, 820f)
                quadTo(632f, 820f, 640f, 819f)
                quadTo(574f, 745f, 536f, 657f)
                quadTo(498f, 569f, 498f, 472f)
                quadTo(498f, 375f, 536f, 287f)
                quadTo(574f, 199f, 640f, 124f)
                quadTo(632f, 123f, 619.42f, 123f)
                lineTo(593f, 123f)
                quadTo(440f, 123f, 330f, 224.96f)
                quadTo(220f, 326.92f, 220f, 471.96f)
                quadTo(220f, 617f, 330f, 718.5f)
                quadTo(440f, 820f, 593f, 820f)
                close()
                moveTo(498f, 471f)
                close()
            }
        }.build()
        return _Nightlight!!
    }

@Suppress("ObjectPropertyName")
private var _Nightlight: ImageVector? = null
