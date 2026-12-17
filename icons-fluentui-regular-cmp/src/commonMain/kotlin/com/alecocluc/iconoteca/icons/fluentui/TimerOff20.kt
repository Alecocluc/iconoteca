package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TimerOff20: ImageVector
    get() {
        if (_TimerOff20 != null) {
            return _TimerOff20!!
        }
        _TimerOff20 = ImageVector.Builder(
            name = "TimerOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.96f, 5.67f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2.32f, -2.31f)
                arcTo(6.98f, 6.98f, 0f, false, true, 2.5f, 11f)
                curveToRelative(0f, -2.13f, 0.96f, -4.05f, 2.46f, -5.33f)
                close()
                moveToRelative(9.16f, 9.16f)
                lineTo(10f, 10.7f)
                verticalLineToRelative(0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(9.7f)
                lineTo(5.67f, 6.39f)
                arcTo(5.99f, 5.99f, 0f, false, false, 9.5f, 17f)
                curveToRelative(1.86f, 0f, 3.52f, -0.85f, 4.62f, -2.17f)
                close()
                moveTo(9f, 6.5f)
                verticalLineToRelative(0.38f)
                lineToRelative(1f, 1f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(6.5f, 4.5f)
                arcToRelative(6f, 6f, 0f, false, true, -0.35f, 2.03f)
                lineToRelative(0.77f, 0.77f)
                arcTo(7f, 7f, 0f, false, false, 6.7f, 4.58f)
                lineToRelative(0.77f, 0.77f)
                arcTo(5.99f, 5.99f, 0f, false, true, 15.5f, 11f)
                close()
                moveToRelative(-8f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(7.66f, 1.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, 0.7f)
                lineToRelative(1.41f, 1.42f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.71f, -0.7f)
                lineToRelative(-1.41f, -1.42f)
                close()
            }
        }.build()
        return _TimerOff20!!
    }

@Suppress("ObjectPropertyName")
private var _TimerOff20: ImageVector? = null
