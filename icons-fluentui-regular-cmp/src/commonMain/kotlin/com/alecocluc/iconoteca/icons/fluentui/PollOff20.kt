package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PollOff20: ImageVector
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
                lineTo(2.15f, 2.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.13f, -0.13f)
                arcTo(2f, 2f, 0f, false, true, 14f, 16f)
                verticalLineToRelative(-1.3f)
                lineToRelative(-2f, -2f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(8.7f)
                close()
                moveToRelative(3f, 3f)
                lineToRelative(-2f, -2f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-4.3f)
                close()
                moveToRelative(4f, 4f)
                verticalLineToRelative(0.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.26f, 0.97f)
                lineTo(15f, 15.7f)
                close()
                moveTo(11f, 4f)
                verticalLineToRelative(4.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(1.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(3f, 7.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(6.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(3.88f)
                close()
                moveTo(2f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _PollOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PollOff20: ImageVector? = null
