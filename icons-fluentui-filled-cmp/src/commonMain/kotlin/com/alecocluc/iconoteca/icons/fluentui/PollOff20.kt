package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PollOff20: ImageVector
    get() {
        if (_PollOff20 != null) {
            return _PollOff20!!
        }
        _PollOff20 = ImageVector.Builder(
            name = "PollOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 8.7f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-3.3f)
                lineToRelative(2f, 2f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, 3.02f, 1.72f)
                lineToRelative(0.13f, 0.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(8f, 8.71f)
                close()
                moveToRelative(6f, -0.7f)
                verticalLineToRelative(3.88f)
                lineToRelative(4f, 4f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveTo(8f, 5.88f)
                lineToRelative(4f, 4f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(1.88f)
                close()
                moveTo(4f, 10f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _PollOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PollOff20: ImageVector? = null
