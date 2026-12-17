package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicOff16: ImageVector
    get() {
        if (_MicOff16 != null) {
            return _MicOff16!!
        }
        _MicOff16 = ImageVector.Builder(
            name = "MicOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.8f, 11.52f)
                lineToRelative(3.35f, 3.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(5.5f, 6.21f)
                verticalLineTo(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.88f, 2.09f)
                lineToRelative(0.72f, 0.71f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4f, 4.47f)
                verticalLineToRelative(1.03f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-1.03f)
                curveToRelative(0.87f, -0.1f, 1.66f, -0.44f, 2.3f, -0.95f)
                close()
                moveTo(8.66f, 9.35f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6.5f, 8f)
                verticalLineToRelative(-0.8f)
                lineToRelative(2.15f, 2.15f)
                close()
                moveToRelative(0.85f, -1.97f)
                verticalLineTo(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, -0.12f)
                lineToRelative(-0.82f, -0.82f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.82f, 0.94f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.12f, 0f, 0.24f, -0.02f, 0.35f)
                lineToRelative(-0.98f, -0.97f)
                close()
                moveToRelative(2.56f, 2.56f)
                lineToRelative(-0.76f, -0.76f)
                curveToRelative(0.13f, -0.37f, 0.2f, -0.77f, 0.2f, -1.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.7f, -0.16f, 1.35f, -0.44f, 1.94f)
                close()
            }
        }.build()
        return _MicOff16!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff16: ImageVector? = null
