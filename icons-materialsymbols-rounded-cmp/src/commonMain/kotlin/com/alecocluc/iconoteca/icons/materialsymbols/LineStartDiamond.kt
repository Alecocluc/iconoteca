package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LineStartDiamond: ImageVector
    get() {
        if (_LineStartDiamond != null) {
            return _LineStartDiamond!!
        }
        _LineStartDiamond = ImageVector.Builder(
            name = "LineStartDiamond",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 675f)
                lineTo(555f, 480f)
                lineTo(360f, 285f)
                lineTo(165f, 480f)
                lineTo(360f, 675f)
                close()
                moveTo(339f, 739f)
                lineTo(101f, 501f)
                quadTo(92f, 492f, 92f, 480f)
                quadTo(92f, 468f, 101f, 459f)
                lineTo(339f, 221f)
                quadTo(348f, 212f, 360f, 212f)
                quadTo(372f, 212f, 381f, 221f)
                lineTo(610f, 450f)
                lineTo(850f, 450f)
                quadTo(863f, 450f, 871.5f, 458.5f)
                quadTo(880f, 467f, 880f, 480f)
                quadTo(880f, 493f, 871.5f, 501.5f)
                quadTo(863f, 510f, 850f, 510f)
                lineTo(610f, 510f)
                lineTo(381f, 739f)
                quadTo(372f, 748f, 360f, 748f)
                quadTo(348f, 748f, 339f, 739f)
                close()
                moveTo(360f, 480f)
                close()
            }
        }.build()
        return _LineStartDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _LineStartDiamond: ImageVector? = null
