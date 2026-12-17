package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicOff20: ImageVector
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
                moveTo(13f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, -0.1f, 0.78f)
                lineTo(7f, 4.88f)
                arcTo(3f, 3f, 0f, false, true, 13f, 5f)
                verticalLineToRelative(5f)
                close()
                moveTo(7f, 7.7f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, 4.74f, 2.45f)
                lineToRelative(1.07f, 1.07f)
                arcTo(4.5f, 4.5f, 0f, false, true, 5.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1.01f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5f, 5.48f)
                verticalLineToRelative(2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2.02f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 3.02f, -1.25f)
                lineToRelative(3.63f, 3.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(7f, 7.71f)
                close()
                moveToRelative(7.8f, 4.98f)
                curveToRelative(0.45f, -0.8f, 0.7f, -1.7f, 0.7f, -2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                curveToRelative(0f, 0.7f, -0.16f, 1.35f, -0.44f, 1.94f)
                lineToRelative(0.74f, 0.74f)
                close()
            }
        }.build()
        return _MicOff20!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff20: ImageVector? = null
