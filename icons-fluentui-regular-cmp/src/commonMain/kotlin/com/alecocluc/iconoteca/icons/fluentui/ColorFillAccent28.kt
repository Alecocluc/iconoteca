package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorFillAccent28: ImageVector
    get() {
        if (_ColorFillAccent28 != null) {
            return _ColorFillAccent28!!
        }
        _ColorFillAccent28 = ImageVector.Builder(
            name = "ColorFillAccent28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.51f, 17.75f)
                lineToRelative(-0.01f, 0.25f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 6.97f, 0.44f)
                curveToRelative(0.48f, 0.45f, 0.78f, 1.1f, 0.78f, 1.81f)
                verticalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(6.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(1.01f)
                lineToRelative(1.1f, 1.1f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 5.3f, 0f)
                lineToRelative(1.1f, -1.1f)
                horizontalLineToRelative(1.75f)
                close()
            }
        }.build()
        return _ColorFillAccent28!!
    }

@Suppress("ObjectPropertyName")
private var _ColorFillAccent28: ImageVector? = null
