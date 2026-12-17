package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TextEditStyle32: ImageVector
    get() {
        if (_TextEditStyle32 != null) {
            return _TextEditStyle32!!
        }
        _TextEditStyle32 = ImageVector.Builder(
            name = "TextEditStyle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.43f, 2.63f)
                arcToRelative(1f, 1f, 0f, false, false, -1.86f, 0f)
                lineTo(3.04f, 16.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.92f, 0.38f)
                lineTo(5.86f, 12f)
                horizontalLineToRelative(7.28f)
                lineToRelative(1.74f, 4.3f)
                lineToRelative(0.77f, -0.77f)
                lineToRelative(-5.22f, -12.9f)
                close()
                moveToRelative(2.3f, 8.37f)
                horizontalLineTo(6.27f)
                lineTo(9.5f, 3f)
                lineToRelative(3.24f, 8f)
                close()
                moveToRelative(15.09f, 0.18f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, -5.71f, 0f)
                lineToRelative(-10.6f, 10.6f)
                curveToRelative(-0.3f, 0.3f, -0.52f, 0.67f, -0.63f, 1.08f)
                lineToRelative(-1.86f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.62f, 0.62f)
                lineToRelative(6.5f, -1.86f)
                curveToRelative(0.4f, -0.11f, 0.78f, -0.33f, 1.08f, -0.63f)
                lineToRelative(10.6f, -10.6f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, 0f, -5.7f)
                close()
                moveToRelative(-5f, 0.7f)
                arcToRelative(3.04f, 3.04f, 0f, true, true, 4.29f, 4.3f)
                lineToRelative(-10.6f, 10.6f)
                curveToRelative(-0.18f, 0.18f, -0.4f, 0.31f, -0.65f, 0.38f)
                lineToRelative(-5.63f, 1.61f)
                lineToRelative(1.6f, -5.64f)
                curveToRelative(0.08f, -0.24f, 0.21f, -0.46f, 0.4f, -0.64f)
                lineToRelative(10.59f, -10.6f)
                close()
            }
        }.build()
        return _TextEditStyle32!!
    }

@Suppress("ObjectPropertyName")
private var _TextEditStyle32: ImageVector? = null
