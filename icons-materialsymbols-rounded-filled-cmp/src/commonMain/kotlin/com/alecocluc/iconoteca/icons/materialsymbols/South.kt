package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.South: ImageVector
    get() {
        if (_South != null) {
            return _South!!
        }
        _South = ImageVector.Builder(
            name = "South",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(469f, 866f)
                quadTo(464f, 864f, 459f, 859f)
                lineTo(221f, 621f)
                quadTo(212f, 612f, 212f, 600f)
                quadTo(212f, 588f, 221f, 579f)
                quadTo(230f, 570f, 242f, 570f)
                quadTo(254f, 570f, 263f, 579f)
                lineTo(450f, 766f)
                lineTo(450f, 110f)
                quadTo(450f, 97f, 458.5f, 88.5f)
                quadTo(467f, 80f, 480f, 80f)
                quadTo(493f, 80f, 501.5f, 88.5f)
                quadTo(510f, 97f, 510f, 110f)
                lineTo(510f, 766f)
                lineTo(697f, 579f)
                quadTo(706f, 570f, 718f, 570f)
                quadTo(730f, 570f, 739f, 579f)
                quadTo(748f, 588f, 748f, 600f)
                quadTo(748f, 612f, 739f, 621f)
                lineTo(501f, 859f)
                quadTo(496f, 864f, 491f, 866f)
                quadTo(486f, 868f, 480f, 868f)
                quadTo(474f, 868f, 469f, 866f)
                close()
            }
        }.build()
        return _South!!
    }

@Suppress("ObjectPropertyName")
private var _South: ImageVector? = null
