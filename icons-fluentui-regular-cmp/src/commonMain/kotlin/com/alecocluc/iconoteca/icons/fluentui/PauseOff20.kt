package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PauseOff20: ImageVector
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
                moveToRelative(3f, 3.7f)
                lineToRelative(-0.85f, -0.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.45f, -0.45f)
                curveToRelative(-0.28f, 0.37f, -0.71f, 0.6f, -1.2f, 0.6f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-3.8f)
                lineToRelative(-4f, -4f)
                verticalLineToRelative(7.8f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 16.5f)
                verticalLineTo(3.7f)
                close()
                moveToRelative(4f, 4f)
                lineToRelative(-3f, -3f)
                verticalLineToRelative(11.8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(7.7f)
                close()
                moveToRelative(6f, 6f)
                verticalLineToRelative(2.8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, -0.32f)
                lineTo(13f, 13.7f)
                close()
                moveTo(7f, 3.5f)
                verticalLineToRelative(1.38f)
                lineToRelative(1f, 1f)
                verticalLineTo(3.5f)
                curveTo(8f, 2.67f, 7.33f, 2f, 6.5f, 2f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.12f, 0f, -0.23f, 0.01f, -0.34f, 0.04f)
                lineToRelative(0.96f, 0.96f)
                horizontalLineTo(6.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(5f, 6.38f)
                lineToRelative(1f, 1f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(10.38f)
                lineToRelative(1f, 1f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(6.38f)
                close()
            }
        }.build()
        return _PauseOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PauseOff20: ImageVector? = null
