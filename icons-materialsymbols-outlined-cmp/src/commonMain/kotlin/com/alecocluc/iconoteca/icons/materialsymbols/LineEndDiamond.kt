package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LineEndDiamond: ImageVector
    get() {
        if (_LineEndDiamond != null) {
            return _LineEndDiamond!!
        }
        _LineEndDiamond = ImageVector.Builder(
            name = "LineEndDiamond",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 675f)
                lineTo(795f, 480f)
                lineTo(600f, 285f)
                lineTo(405f, 480f)
                lineTo(600f, 675f)
                close()
                moveTo(600f, 760f)
                lineTo(350f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(350f, 450f)
                lineTo(600f, 200f)
                lineTo(880f, 480f)
                lineTo(600f, 760f)
                close()
                moveTo(600f, 480f)
                close()
            }
        }.build()
        return _LineEndDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndDiamond: ImageVector? = null
