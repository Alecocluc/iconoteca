package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatSize: ImageVector
    get() {
        if (_FormatSize != null) {
            return _FormatSize!!
        }
        _FormatSize = ImageVector.Builder(
            name = "FormatSize",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(570f, 800f)
                lineTo(570f, 260f)
                lineTo(360f, 260f)
                lineTo(360f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 260f)
                lineTo(670f, 260f)
                lineTo(670f, 800f)
                lineTo(570f, 800f)
                close()
                moveTo(210f, 800f)
                lineTo(210f, 460f)
                lineTo(80f, 460f)
                lineTo(80f, 360f)
                lineTo(440f, 360f)
                lineTo(440f, 460f)
                lineTo(310f, 460f)
                lineTo(310f, 800f)
                lineTo(210f, 800f)
                close()
            }
        }.build()
        return _FormatSize!!
    }

@Suppress("ObjectPropertyName")
private var _FormatSize: ImageVector? = null
