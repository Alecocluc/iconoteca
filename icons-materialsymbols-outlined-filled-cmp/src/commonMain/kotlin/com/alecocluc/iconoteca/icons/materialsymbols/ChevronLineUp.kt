package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChevronLineUp: ImageVector
    get() {
        if (_ChevronLineUp != null) {
            return _ChevronLineUp!!
        }
        _ChevronLineUp = ImageVector.Builder(
            name = "ChevronLineUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 300f)
                lineTo(240f, 240f)
                lineTo(720f, 240f)
                lineTo(720f, 300f)
                lineTo(240f, 300f)
                close()
                moveTo(292f, 732f)
                lineTo(249f, 689f)
                lineTo(480f, 458f)
                lineTo(715f, 693f)
                lineTo(672f, 736f)
                lineTo(480f, 544f)
                lineTo(292f, 732f)
                close()
            }
        }.build()
        return _ChevronLineUp!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronLineUp: ImageVector? = null
