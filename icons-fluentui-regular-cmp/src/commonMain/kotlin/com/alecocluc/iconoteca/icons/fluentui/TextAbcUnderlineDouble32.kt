package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextAbcUnderlineDouble32: ImageVector
    get() {
        if (_TextAbcUnderlineDouble32 != null) {
            return _TextAbcUnderlineDouble32!!
        }
        _TextAbcUnderlineDouble32 = ImageVector.Builder(
            name = "TextAbcUnderlineDouble32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.92f, 0.6f)
                lineToRelative(3.5f, 8f)
                arcToRelative(1f, 1f, 0f, true, true, -1.84f, 0.8f)
                lineToRelative(-0.6f, -1.4f)
                horizontalLineTo(5.52f)
                lineToRelative(-0.61f, 1.4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, -0.8f)
                lineToRelative(3.5f, -8f)
                arcTo(1f, 1f, 0f, false, true, 7.5f, 5f)
                close()
                moveToRelative(1.1f, 6f)
                lineTo(7.5f, 8.5f)
                lineTo(6.4f, 11f)
                horizontalLineToRelative(2.2f)
                close()
                moveTo(4f, 19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(24f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(24f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(9f, -19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.5f)
                arcToRelative(3f, 3f, 0f, false, true, 2.46f, 4.72f)
                arcTo(3f, 3f, 0f, false, true, 17f, 15f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                close()
                moveToRelative(2f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineTo(15f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(8f, 1f)
                curveToRelative(0f, -1.18f, 0.3f, -1.93f, 0.65f, -2.37f)
                curveToRelative(0.34f, -0.42f, 0.8f, -0.63f, 1.33f, -0.63f)
                curveToRelative(0.66f, 0f, 1.23f, 0.32f, 1.6f, 1.18f)
                arcToRelative(1f, 1f, 0f, true, false, 1.84f, -0.8f)
                arcTo(3.67f, 3.67f, 0f, false, false, 24.98f, 5f)
                curveToRelative(-1.11f, 0f, -2.15f, 0.46f, -2.88f, 1.37f)
                curveToRelative(-0.73f, 0.9f, -1.1f, 2.14f, -1.1f, 3.63f)
                curveToRelative(0f, 1.5f, 0.37f, 2.74f, 1.1f, 3.63f)
                arcTo(3.64f, 3.64f, 0f, false, false, 24.98f, 15f)
                curveToRelative(1.53f, 0f, 2.78f, -0.87f, 3.44f, -2.38f)
                arcToRelative(1f, 1f, 0f, true, false, -1.84f, -0.8f)
                curveToRelative(-0.37f, 0.86f, -0.94f, 1.18f, -1.6f, 1.18f)
                curveToRelative(-0.53f, 0f, -0.99f, -0.2f, -1.33f, -0.63f)
                curveToRelative(-0.36f, -0.44f, -0.65f, -1.2f, -0.65f, -2.37f)
                close()
            }
        }.build()
        return _TextAbcUnderlineDouble32!!
    }

@Suppress("ObjectPropertyName")
private var _TextAbcUnderlineDouble32: ImageVector? = null
