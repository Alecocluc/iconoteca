package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PauseOff20: ImageVector
    get() {
        if (_PauseOff20 != null) {
            return _PauseOff20!!
        }
        _PauseOff20 = ImageVector.Builder(
            name = "PauseOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3.7f)
                verticalLineToRelative(12.8f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8.7f)
                lineToRelative(4f, 4f)
                verticalLineToRelative(3.8f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.49f, 0f, 0.92f, -0.23f, 1.2f, -0.6f)
                lineToRelative(0.45f, 0.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.85f, 0.86f)
                close()
                moveToRelative(9f, 6.18f)
                lineToRelative(5f, 5f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(6.38f)
                close()
                moveTo(4.16f, 2.04f)
                lineTo(8f, 5.88f)
                verticalLineTo(3.5f)
                curveTo(8f, 2.67f, 7.33f, 2f, 6.5f, 2f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.12f, 0f, -0.23f, 0.01f, -0.34f, 0.04f)
                close()
            }
        }.build()
        return _PauseOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PauseOff20: ImageVector? = null
