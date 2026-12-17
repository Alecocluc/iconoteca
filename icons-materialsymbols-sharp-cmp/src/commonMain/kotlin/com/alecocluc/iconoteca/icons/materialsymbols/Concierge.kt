package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Concierge: ImageVector
    get() {
        if (_Concierge != null) {
            return _Concierge!!
        }
        _Concierge = ImageVector.Builder(
            name = "Concierge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 518f)
                lineTo(40f, 124f)
                lineTo(255f, 124f)
                lineTo(255f, 181f)
                lineTo(566f, 92f)
                lineTo(880f, 188f)
                lineTo(880f, 325f)
                lineTo(668f, 325f)
                lineTo(668f, 398f)
                lineTo(349f, 518f)
                lineTo(40f, 518f)
                close()
                moveTo(100f, 458f)
                lineTo(194f, 458f)
                lineTo(194f, 184f)
                lineTo(100f, 184f)
                lineTo(100f, 458f)
                close()
                moveTo(255f, 458f)
                lineTo(339f, 458f)
                lineTo(604f, 357f)
                lineTo(604f, 325f)
                lineTo(527f, 325f)
                lineTo(412f, 363f)
                lineTo(390f, 305f)
                lineTo(519f, 265f)
                lineTo(818f, 265f)
                lineTo(818f, 232f)
                lineTo(562f, 154f)
                lineTo(255f, 244f)
                lineTo(255f, 458f)
                close()
                moveTo(400f, 880f)
                lineTo(920f, 880f)
                lineTo(920f, 820f)
                lineTo(400f, 820f)
                lineTo(400f, 880f)
                close()
                moveTo(440f, 760f)
                lineTo(880f, 760f)
                quadTo(880f, 679f, 828.5f, 618.5f)
                quadTo(777f, 558f, 700f, 544.18f)
                lineTo(700f, 480f)
                lineTo(620f, 480f)
                lineTo(620f, 544.18f)
                quadTo(542f, 558f, 491f, 618.5f)
                quadTo(440f, 679f, 440f, 760f)
                close()
                moveTo(511f, 700f)
                quadTo(529f, 656f, 569f, 628f)
                quadTo(609f, 600f, 660.21f, 600f)
                quadTo(710f, 600f, 750f, 628f)
                quadTo(790f, 656f, 808f, 700f)
                lineTo(511f, 700f)
                close()
                moveTo(660f, 700f)
                close()
            }
        }.build()
        return _Concierge!!
    }

@Suppress("ObjectPropertyName")
private var _Concierge: ImageVector? = null
