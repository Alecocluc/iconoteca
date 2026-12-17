package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PollOff16: ImageVector
    get() {
        if (_PollOff16 != null) {
            return _PollOff16!!
        }
        _PollOff16 = ImageVector.Builder(
            name = "PollOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6.7f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-2.3f)
                lineToRelative(1f, 1f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, false, 3.02f, 1.72f)
                lineToRelative(0.13f, 0.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(6f, 6.71f)
                close()
                moveToRelative(5f, 0.3f)
                verticalLineToRelative(1.88f)
                lineToRelative(4f, 4f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveTo(6f, 3f)
                verticalLineToRelative(0.88f)
                lineToRelative(4f, 4f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveTo(1f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _PollOff16!!
    }

@Suppress("ObjectPropertyName")
private var _PollOff16: ImageVector? = null
