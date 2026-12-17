package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TimerOff24: ImageVector
    get() {
        if (_TimerOff24 != null) {
            return _TimerOff24!!
        }
        _TimerOff24 = ImageVector.Builder(
            name = "TimerOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(4f, 4f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 12.01f, 12.01f)
                lineToRelative(2.49f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.07f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(9.34f, 11.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.36f, -0.33f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineToRelative(-0.94f)
                lineToRelative(1.37f, 1.37f)
                close()
                moveToRelative(0.13f, -4.93f)
                verticalLineToRelative(0.82f)
                lineToRelative(7.13f, 7.13f)
                arcTo(8.5f, 8.5f, 0f, false, false, 8.8f, 5.62f)
                lineToRelative(2.63f, 2.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.3f, 0.4f)
                lineToRelative(0.01f, 0.1f)
                close()
                moveToRelative(6.42f, -3.63f)
                lineToRelative(0.08f, 0.06f)
                lineToRelative(1.15f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, 1.2f)
                lineToRelative(-0.08f, -0.06f)
                lineToRelative(-1.15f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.9f, -1.2f)
                close()
                moveTo(14.25f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(4.6f)
                close()
            }
        }.build()
        return _TimerOff24!!
    }

@Suppress("ObjectPropertyName")
private var _TimerOff24: ImageVector? = null
