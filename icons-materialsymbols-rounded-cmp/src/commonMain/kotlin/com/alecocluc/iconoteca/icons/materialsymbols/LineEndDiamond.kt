package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LineEndDiamond: ImageVector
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
                moveTo(579f, 739f)
                lineTo(350f, 510f)
                lineTo(110f, 510f)
                quadTo(97f, 510f, 88.5f, 501.5f)
                quadTo(80f, 493f, 80f, 480f)
                quadTo(80f, 467f, 88.5f, 458.5f)
                quadTo(97f, 450f, 110f, 450f)
                lineTo(350f, 450f)
                lineTo(579f, 221f)
                quadTo(588f, 212f, 600f, 212f)
                quadTo(612f, 212f, 621f, 221f)
                lineTo(859f, 459f)
                quadTo(868f, 468f, 868f, 480f)
                quadTo(868f, 492f, 859f, 501f)
                lineTo(621f, 739f)
                quadTo(612f, 748f, 600f, 748f)
                quadTo(588f, 748f, 579f, 739f)
                close()
                moveTo(600f, 480f)
                close()
            }
        }.build()
        return _LineEndDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndDiamond: ImageVector? = null
