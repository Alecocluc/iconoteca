package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MenstrualHealth: ImageVector
    get() {
        if (_MenstrualHealth != null) {
            return _MenstrualHealth!!
        }
        _MenstrualHealth = ImageVector.Builder(
            name = "MenstrualHealth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 100f)
                lineTo(80f, 480f)
                quadTo(80f, 582f, 126f, 667.5f)
                quadTo(172f, 753f, 249f, 807f)
                quadTo(212f, 765f, 191f, 712.5f)
                quadTo(170f, 660f, 170f, 600f)
                quadTo(170f, 533f, 204.5f, 448.5f)
                quadTo(239f, 364f, 302f, 267f)
                lineTo(80f, 100f)
                close()
                moveTo(480f, 122f)
                quadTo(366f, 259f, 298f, 381f)
                quadTo(230f, 503f, 230f, 600f)
                quadTo(230f, 704f, 303f, 777f)
                quadTo(376f, 850f, 480f, 850f)
                quadTo(584f, 850f, 657f, 777f)
                quadTo(730f, 704f, 730f, 600f)
                quadTo(730f, 503f, 661.5f, 380.5f)
                quadTo(593f, 258f, 480f, 122f)
                close()
                moveTo(880f, 100f)
                lineTo(658f, 267f)
                quadTo(721f, 364f, 755.5f, 448.5f)
                quadTo(790f, 533f, 790f, 600f)
                quadTo(790f, 660f, 769f, 712.5f)
                quadTo(748f, 765f, 711f, 807f)
                quadTo(788f, 753f, 834f, 667.5f)
                quadTo(880f, 582f, 880f, 480f)
                lineTo(880f, 100f)
                close()
            }
        }.build()
        return _MenstrualHealth!!
    }

@Suppress("ObjectPropertyName")
private var _MenstrualHealth: ImageVector? = null
