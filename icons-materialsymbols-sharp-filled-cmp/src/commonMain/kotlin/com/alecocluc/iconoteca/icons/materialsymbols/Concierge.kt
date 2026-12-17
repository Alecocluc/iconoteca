package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Concierge: ImageVector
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
                lineTo(194f, 518f)
                lineTo(194f, 124f)
                lineTo(40f, 124f)
                lineTo(40f, 518f)
                close()
                moveTo(255f, 518f)
                lineTo(349f, 518f)
                lineTo(668f, 398f)
                lineTo(668f, 325f)
                lineTo(528f, 325f)
                lineTo(412f, 363f)
                lineTo(402f, 335f)
                lineTo(518f, 295f)
                lineTo(880f, 295f)
                lineTo(880f, 188f)
                lineTo(566f, 92f)
                lineTo(255f, 181f)
                lineTo(255f, 518f)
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
                quadTo(777f, 558f, 700f, 544f)
                lineTo(700f, 480f)
                lineTo(620f, 480f)
                lineTo(620f, 544f)
                quadTo(542f, 558f, 491f, 618.5f)
                quadTo(440f, 679f, 440f, 760f)
                close()
            }
        }.build()
        return _Concierge!!
    }

@Suppress("ObjectPropertyName")
private var _Concierge: ImageVector? = null
