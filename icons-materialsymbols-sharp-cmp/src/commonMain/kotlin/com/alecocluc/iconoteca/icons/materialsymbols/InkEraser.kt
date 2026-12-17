package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.InkEraser: ImageVector
    get() {
        if (_InkEraser != null) {
            return _InkEraser!!
        }
        _InkEraser = ImageVector.Builder(
            name = "InkEraser",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(678f, 740f)
                lineTo(881f, 740f)
                lineTo(881f, 800f)
                lineTo(618f, 800f)
                lineTo(678f, 740f)
                close()
                moveTo(179f, 800f)
                lineTo(58f, 675f)
                lineTo(595f, 91f)
                lineTo(883f, 393f)
                lineTo(503f, 800f)
                lineTo(179f, 800f)
                close()
                moveTo(480f, 740f)
                lineTo(804f, 388f)
                lineTo(597f, 171f)
                lineTo(142f, 674f)
                lineTo(206f, 740f)
                lineTo(480f, 740f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _InkEraser!!
    }

@Suppress("ObjectPropertyName")
private var _InkEraser: ImageVector? = null
