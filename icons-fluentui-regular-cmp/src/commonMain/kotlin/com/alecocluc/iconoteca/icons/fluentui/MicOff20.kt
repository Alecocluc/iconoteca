package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicOff20: ImageVector
    get() {
        if (_MicOff20 != null) {
            return _MicOff20!!
        }
        _MicOff20 = ImageVector.Builder(
            name = "MicOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                verticalLineToRelative(4.88f)
                lineToRelative(0.9f, 0.9f)
                arcTo(3f, 3f, 0f, false, false, 13f, 10f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -6f, -0.12f)
                lineToRelative(1f, 1f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                close()
                moveTo(7f, 7.7f)
                lineTo(2.15f, 2.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-3.63f, -3.62f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -3.02f, 1.25f)
                verticalLineToRelative(2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2.02f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5f, -5.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 7.3f, 3.52f)
                lineToRelative(-1.06f, -1.07f)
                arcTo(3f, 3f, 0f, false, true, 7f, 10f)
                verticalLineTo(7.7f)
                close()
                moveToRelative(4.02f, 4.02f)
                lineTo(8f, 8.71f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, false, 3.02f, 1.72f)
                close()
                moveToRelative(3.78f, 0.96f)
                lineToRelative(-0.74f, -0.74f)
                curveToRelative(0.28f, -0.59f, 0.44f, -1.25f, 0.44f, -1.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.97f, -0.25f, 1.89f, -0.7f, 2.68f)
                close()
            }
        }.build()
        return _MicOff20!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff20: ImageVector? = null
