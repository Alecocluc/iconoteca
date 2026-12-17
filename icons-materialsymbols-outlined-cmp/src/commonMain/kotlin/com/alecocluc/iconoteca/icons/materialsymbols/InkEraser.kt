package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.InkEraser: ImageVector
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
                lineTo(98f, 716f)
                quadTo(80f, 699f, 80.5f, 674.5f)
                quadTo(81f, 650f, 97f, 633f)
                lineTo(555f, 135f)
                quadTo(571f, 118f, 595.57f, 118f)
                quadTo(620.13f, 118f, 637f, 135f)
                lineTo(842f, 350f)
                quadTo(859f, 367f, 860f, 392f)
                quadTo(861f, 417f, 844f, 434f)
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
