package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorFillAccent16: ImageVector
    get() {
        if (_ColorFillAccent16 != null) {
            return _ColorFillAccent16!!
        }
        _ColorFillAccent16 = ImageVector.Builder(
            name = "ColorFillAccent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.77f, 11.35f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.54f, 0f)
                lineTo(3.47f, 9.6f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2.5f, 11f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0.6f, 0f, 1.12f, -0.35f, 1.36f, -0.87f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.35f, -2.52f)
                lineToRelative(-1.24f, 1.24f)
                close()
            }
        }.build()
        return _ColorFillAccent16!!
    }

@Suppress("ObjectPropertyName")
private var _ColorFillAccent16: ImageVector? = null
