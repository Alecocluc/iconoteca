package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TempleHindu: ImageVector
    get() {
        if (_TempleHindu != null) {
            return _TempleHindu!!
        }
        _TempleHindu = ImageVector.Builder(
            name = "TempleHindu",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 280f)
                lineTo(369f, 116f)
                lineTo(369f, 40f)
                lineTo(429f, 40f)
                lineTo(429f, 120f)
                lineTo(530f, 120f)
                lineTo(530f, 40f)
                lineTo(590f, 40f)
                lineTo(590f, 111f)
                lineTo(640f, 280f)
                lineTo(320f, 280f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 440f)
                lineTo(140f, 440f)
                lineTo(140f, 520f)
                lineTo(247f, 520f)
                lineTo(253f, 500f)
                lineTo(707f, 500f)
                lineTo(713f, 520f)
                lineTo(820f, 520f)
                lineTo(820f, 440f)
                lineTo(880f, 440f)
                lineTo(880f, 880f)
                lineTo(530f, 880f)
                lineTo(530f, 670f)
                lineTo(430f, 670f)
                lineTo(430f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(271f, 440f)
                lineTo(302f, 340f)
                lineTo(658f, 340f)
                lineTo(689f, 440f)
                lineTo(271f, 440f)
                close()
            }
        }.build()
        return _TempleHindu!!
    }

@Suppress("ObjectPropertyName")
private var _TempleHindu: ImageVector? = null
