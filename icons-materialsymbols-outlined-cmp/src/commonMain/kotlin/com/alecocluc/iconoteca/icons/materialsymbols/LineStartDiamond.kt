package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LineStartDiamond: ImageVector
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
                moveTo(360f, 760f)
                lineTo(80f, 480f)
                lineTo(360f, 200f)
                lineTo(610f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(610f, 510f)
                lineTo(360f, 760f)
                close()
                moveTo(360f, 480f)
                close()
            }
        }.build()
        return _LineStartDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _LineStartDiamond: ImageVector? = null
