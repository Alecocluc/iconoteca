package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorFillAccent20: ImageVector
    get() {
        if (_ColorFillAccent20 != null) {
            return _ColorFillAccent20!!
        }
        _ColorFillAccent20 = ImageVector.Builder(
            name = "ColorFillAccent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.84f, 12.5f)
                horizontalLineTo(4f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(12f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.3f, -0.09f, -0.57f, -0.23f, -0.8f)
                arcToRelative(2.67f, 2.67f, 0f, false, true, -2.52f, 1.8f)
                curveToRelative(-1.6f, 0f, -2.51f, -1.27f, -2.7f, -2.5f)
                horizontalLineToRelative(-1.07f)
                lineToRelative(-0.95f, 0.95f)
                arcToRelative(3f, 3f, 0f, false, true, -4.24f, 0f)
                lineToRelative(-0.95f, -0.95f)
                close()
            }
        }.build()
        return _ColorFillAccent20!!
    }

@Suppress("ObjectPropertyName")
private var _ColorFillAccent20: ImageVector? = null
