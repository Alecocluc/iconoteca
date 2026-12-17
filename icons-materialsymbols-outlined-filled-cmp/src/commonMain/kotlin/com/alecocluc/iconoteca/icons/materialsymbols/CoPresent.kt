package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CoPresent: ImageVector
    get() {
        if (_CoPresent != null) {
            return _CoPresent!!
        }
        _CoPresent = ImageVector.Builder(
            name = "CoPresent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(860f, 829f)
                lineTo(860f, 180f)
                lineTo(100f, 180f)
                lineTo(100f, 500f)
                lineTo(40f, 500f)
                lineTo(40f, 180f)
                quadTo(40f, 155f, 57.5f, 137.5f)
                quadTo(75f, 120f, 100f, 120f)
                lineTo(860f, 120f)
                quadTo(885f, 120f, 902.5f, 137.5f)
                quadTo(920f, 155f, 920f, 180f)
                lineTo(920f, 760f)
                quadTo(920f, 786f, 903f, 805.5f)
                quadTo(886f, 825f, 860f, 829f)
                close()
                moveTo(252f, 517f)
                quadTo(210f, 475f, 210f, 409f)
                quadTo(210f, 343f, 252f, 301f)
                quadTo(294f, 259f, 360f, 259f)
                quadTo(426f, 259f, 468f, 301f)
                quadTo(510f, 343f, 510f, 409f)
                quadTo(510f, 475f, 468f, 517f)
                quadTo(426f, 559f, 360f, 559f)
                quadTo(294f, 559f, 252f, 517f)
                close()
                moveTo(40f, 880f)
                lineTo(40f, 786f)
                quadTo(40f, 748f, 59f, 721f)
                quadTo(78f, 694f, 108f, 680f)
                quadTo(175f, 650f, 236.5f, 635f)
                quadTo(298f, 620f, 360f, 620f)
                quadTo(422f, 620f, 483f, 635.5f)
                quadTo(544f, 651f, 611f, 680f)
                quadTo(642f, 694f, 661f, 721f)
                quadTo(680f, 748f, 680f, 786f)
                lineTo(680f, 880f)
                lineTo(40f, 880f)
                close()
            }
        }.build()
        return _CoPresent!!
    }

@Suppress("ObjectPropertyName")
private var _CoPresent: ImageVector? = null
