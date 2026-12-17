package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TimerOff24: ImageVector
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
                moveToRelative(13.88f, 16f)
                arcToRelative(7f, 7f, 0f, true, true, -9.89f, -9.89f)
                lineToRelative(3.98f, 3.98f)
                verticalLineToRelative(1.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.37f, 0.33f)
                lineToRelative(4.54f, 4.55f)
                close()
                moveToRelative(-5.72f, -9.97f)
                lineToRelative(1.31f, 1.32f)
                verticalLineTo(8.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.31f, -0.4f)
                close()
                moveTo(19f, 13.5f)
                arcToRelative(7f, 7f, 0f, false, true, -0.3f, 2.02f)
                lineToRelative(1.18f, 1.18f)
                arcTo(8.5f, 8.5f, 0f, false, false, 8.8f, 5.62f)
                lineTo(9.97f, 6.8f)
                arcTo(7f, 7f, 0f, false, true, 19f, 13.5f)
                close()
                moveToRelative(0.15f, -8.39f)
                lineToRelative(0.08f, 0.06f)
                lineToRelative(1.16f, 0.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.88f, 1.21f)
                lineToRelative(-0.08f, -0.06f)
                lineToRelative(-1.16f, -0.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.88f, -1.22f)
                close()
                moveToRelative(-4.9f, -2.61f)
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
