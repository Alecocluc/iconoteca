package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PhotoFrame: ImageVector
    get() {
        if (_PhotoFrame != null) {
            return _PhotoFrame!!
        }
        _PhotoFrame = ImageVector.Builder(
            name = "PhotoFrame",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 760f)
                lineTo(40f, 760f)
                lineTo(40f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 760f)
                lineTo(800f, 760f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(100f, 700f)
                lineTo(860f, 700f)
                lineTo(860f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 700f)
                close()
                moveTo(220f, 590f)
                lineTo(740f, 590f)
                lineTo(580f, 376f)
                lineTo(440f, 556f)
                lineTo(340f, 436f)
                lineTo(220f, 590f)
                close()
                moveTo(100f, 700f)
                lineTo(100f, 220f)
                lineTo(100f, 700f)
                close()
            }
        }.build()
        return _PhotoFrame!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoFrame: ImageVector? = null
