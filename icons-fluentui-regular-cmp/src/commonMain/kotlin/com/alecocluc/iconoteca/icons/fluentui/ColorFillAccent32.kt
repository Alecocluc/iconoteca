package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorFillAccent32: ImageVector
    get() {
        if (_ColorFillAccent32 != null) {
            return _ColorFillAccent32!!
        }
        _ColorFillAccent32 = ImageVector.Builder(
            name = "ColorFillAccent32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.2f, 21.22f)
                arcToRelative(6f, 6f, 0f, false, false, 8.5f, 0f)
                lineTo(17.9f, 20f)
                horizontalLineToRelative(0.72f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 8.86f, 1f)
                verticalLineToRelative(-0.18f)
                curveToRelative(0.32f, 0.4f, 0.51f, 0.89f, 0.51f, 1.43f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 28f, 4f, 27f, 4f, 25.75f)
                verticalLineToRelative(-3.5f)
                curveTo(4f, 21.01f, 5f, 20f, 6.25f, 20f)
                horizontalLineToRelative(0.74f)
                lineToRelative(1.22f, 1.22f)
                close()
            }
        }.build()
        return _ColorFillAccent32!!
    }

@Suppress("ObjectPropertyName")
private var _ColorFillAccent32: ImageVector? = null
