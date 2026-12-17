package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EyeOff20: ImageVector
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
                lineToRelative(1.59f, 1.59f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 4.88f, 4.88f)
                lineToRelative(4.32f, 4.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(10.12f, 8f)
                lineToRelative(3.37f, 3.37f)
                arcTo(3.5f, 3.5f, 0f, false, false, 10.12f, 8f)
                close()
                moveTo(7.53f, 5.41f)
                lineToRelative(0.8f, 0.8f)
                curveTo(8.87f, 6.07f, 9.43f, 6f, 10f, 6f)
                curveToRelative(3.2f, 0f, 6.06f, 2.33f, 6.74f, 5.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, -0.2f)
                arcTo(7.97f, 7.97f, 0f, false, false, 10f, 5f)
                curveToRelative(-0.86f, 0f, -1.69f, 0.14f, -2.47f, 0.41f)
                close()
            }
        }.build()
        return _EyeOff20!!
    }

@Suppress("ObjectPropertyName")
private var _EyeOff20: ImageVector? = null
