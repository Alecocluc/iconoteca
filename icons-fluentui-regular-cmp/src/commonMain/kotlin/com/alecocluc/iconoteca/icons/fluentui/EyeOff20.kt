package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeOff20: ImageVector
    get() {
        if (_EyeOff20 != null) {
            return _EyeOff20!!
        }
        _EyeOff20 = ImageVector.Builder(
            name = "EyeOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, -3.37f, 5.05f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, 0.2f)
                arcToRelative(7.09f, 7.09f, 0f, false, true, 3.1f, -4.53f)
                lineToRelative(1.6f, 1.59f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 4.88f, 4.89f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(9.27f, 10.68f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -3.45f, -3.45f)
                lineToRelative(3.45f, 3.45f)
                close()
                moveToRelative(-2f, -4.83f)
                lineToRelative(3.38f, 3.38f)
                arcTo(3.5f, 3.5f, 0f, false, false, 10.12f, 8f)
                close()
                moveTo(10f, 6f)
                curveToRelative(-0.57f, 0f, -1.13f, 0.07f, -1.67f, 0.21f)
                lineToRelative(-0.8f, -0.8f)
                arcTo(7.65f, 7.65f, 0f, false, true, 10f, 5f)
                curveToRelative(3.7f, 0f, 6.94f, 2.67f, 7.72f, 6.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.98f, 0.2f)
                arcTo(6.97f, 6.97f, 0f, false, false, 10f, 6f)
                close()
            }
        }.build()
        return _EyeOff20!!
    }

@Suppress("ObjectPropertyName")
private var _EyeOff20: ImageVector? = null
