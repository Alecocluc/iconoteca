package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WindowClosed: ImageVector
    get() {
        if (_WindowClosed != null) {
            return _WindowClosed!!
        }
        _WindowClosed = ImageVector.Builder(
            name = "WindowClosed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(250f, 450f)
                lineTo(440f, 450f)
                lineTo(440f, 410f)
                lineTo(520f, 410f)
                lineTo(520f, 450f)
                lineTo(710f, 450f)
                lineTo(710f, 210f)
                lineTo(250f, 210f)
                lineTo(250f, 450f)
                close()
                moveTo(250f, 750f)
                lineTo(710f, 750f)
                lineTo(710f, 510f)
                lineTo(250f, 510f)
                lineTo(250f, 750f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 780f)
                close()
            }
        }.build()
        return _WindowClosed!!
    }

@Suppress("ObjectPropertyName")
private var _WindowClosed: ImageVector? = null
