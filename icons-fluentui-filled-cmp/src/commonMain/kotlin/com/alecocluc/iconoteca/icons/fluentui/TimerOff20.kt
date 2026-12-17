package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TimerOff20: ImageVector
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
                moveTo(10f, 10.71f)
                lineToRelative(-1f, -1f)
                verticalLineToRelative(1.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.8f)
                close()
                moveToRelative(0f, -4.21f)
                verticalLineToRelative(1.38f)
                lineToRelative(5.92f, 5.92f)
                arcTo(7f, 7f, 0f, false, false, 6.7f, 4.58f)
                lineTo(9f, 6.88f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-3f, -4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(7.45f, 1.43f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                lineToRelative(1.42f, 1.41f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.71f)
                lineToRelative(-1.42f, -1.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.71f)
                close()
            }
        }.build()
        return _TimerOff20!!
    }

@Suppress("ObjectPropertyName")
private var _TimerOff20: ImageVector? = null
