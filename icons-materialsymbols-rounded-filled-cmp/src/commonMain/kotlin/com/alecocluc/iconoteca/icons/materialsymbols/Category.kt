package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Category: ImageVector
    get() {
        if (_Category != null) {
            return _Category!!
        }
        _Category = ImageVector.Builder(
            name = "Category",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(289f, 388f)
                lineTo(456f, 121f)
                quadTo(461f, 114f, 467f, 110.5f)
                quadTo(473f, 107f, 481f, 107f)
                quadTo(489f, 107f, 495f, 110.5f)
                quadTo(501f, 114f, 506f, 121f)
                lineTo(673f, 388f)
                quadTo(678f, 396f, 677.5f, 404f)
                quadTo(677f, 412f, 673f, 419f)
                quadTo(669f, 426f, 662.4f, 430f)
                quadTo(655.8f, 434f, 647f, 434f)
                lineTo(315f, 434f)
                quadTo(306.2f, 434f, 299.6f, 430f)
                quadTo(293f, 426f, 289f, 419f)
                quadTo(285f, 412f, 284.5f, 404f)
                quadTo(284f, 396f, 289f, 388f)
                close()
                moveTo(706f, 880f)
                quadTo(633.5f, 880f, 582.75f, 829.25f)
                quadTo(532f, 778.5f, 532f, 706f)
                quadTo(532f, 633.5f, 582.75f, 582.75f)
                quadTo(633.5f, 532f, 706f, 532f)
                quadTo(778.5f, 532f, 829.25f, 582.75f)
                quadTo(880f, 633.5f, 880f, 706f)
                quadTo(880f, 778.5f, 829.25f, 829.25f)
                quadTo(778.5f, 880f, 706f, 880f)
                close()
                moveTo(120f, 825f)
                lineTo(120f, 581f)
                quadTo(120f, 568.25f, 128.63f, 559.62f)
                quadTo(137.25f, 551f, 150f, 551f)
                lineTo(394f, 551f)
                quadTo(406.75f, 551f, 415.38f, 559.62f)
                quadTo(424f, 568.25f, 424f, 581f)
                lineTo(424f, 825f)
                quadTo(424f, 837.75f, 415.38f, 846.37f)
                quadTo(406.75f, 855f, 394f, 855f)
                lineTo(150f, 855f)
                quadTo(137.25f, 855f, 128.63f, 846.37f)
                quadTo(120f, 837.75f, 120f, 825f)
                close()
            }
        }.build()
        return _Category!!
    }

@Suppress("ObjectPropertyName")
private var _Category: ImageVector? = null
