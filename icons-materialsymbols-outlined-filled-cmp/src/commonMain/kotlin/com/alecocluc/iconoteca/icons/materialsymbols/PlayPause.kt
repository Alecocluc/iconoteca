package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlayPause: ImageVector
    get() {
        if (_PlayPause != null) {
            return _PlayPause!!
        }
        _PlayPause = ImageVector.Builder(
            name = "PlayPause",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 628f)
                lineTo(200f, 332f)
                lineTo(420f, 480f)
                lineTo(200f, 628f)
                close()
                moveTo(540f, 640f)
                lineTo(540f, 320f)
                lineTo(600f, 320f)
                lineTo(600f, 640f)
                lineTo(540f, 640f)
                close()
                moveTo(700f, 640f)
                lineTo(700f, 320f)
                lineTo(760f, 320f)
                lineTo(760f, 640f)
                lineTo(700f, 640f)
                close()
            }
        }.build()
        return _PlayPause!!
    }

@Suppress("ObjectPropertyName")
private var _PlayPause: ImageVector? = null
