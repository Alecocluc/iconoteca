package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicOff12: ImageVector
    get() {
        if (_MicOff12 != null) {
            return _MicOff12!!
        }
        _MicOff12 = ImageVector.Builder(
            name = "MicOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.16f, 8.87f)
                curveToRelative(-0.49f, 0.31f, -1.05f, 0.52f, -1.66f, 0.6f)
                verticalLineToRelative(1.03f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(9.47f)
                arcTo(4f, 4f, 0f, false, true, 2f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, 4.43f, 2.64f)
                lineToRelative(-0.75f, -0.76f)
                arcTo(2f, 2f, 0f, false, true, 4f, 5.5f)
                verticalLineToRelative(-0.8f)
                lineTo(1.15f, 1.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(7f, 3f)
                verticalLineToRelative(1.88f)
                lineToRelative(0.97f, 0.97f)
                curveToRelative(0.02f, -0.11f, 0.03f, -0.23f, 0.03f, -0.35f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -3.78f, -0.9f)
                lineToRelative(0.79f, 0.79f)
                arcTo(1f, 1f, 0f, false, true, 7f, 3f)
                close()
                moveToRelative(1.77f, 3.65f)
                lineToRelative(0.75f, 0.75f)
                curveToRelative(0.3f, -0.57f, 0.48f, -1.21f, 0.48f, -1.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -0.23f, 1.15f)
                close()
            }
        }.build()
        return _MicOff12!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff12: ImageVector? = null
