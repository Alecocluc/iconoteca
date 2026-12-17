package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PollOff16: ImageVector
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
                lineTo(1.15f, 1.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.13f, -0.13f)
                arcTo(2f, 2f, 0f, false, true, 11f, 13f)
                verticalLineToRelative(-1.3f)
                lineToRelative(-1f, -1f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(6.7f)
                close()
                moveToRelative(3f, 3f)
                lineToRelative(-2f, -2f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9.7f)
                close()
                moveToRelative(3f, 3f)
                verticalLineToRelative(0.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.26f, 0.97f)
                lineTo(12f, 12.7f)
                close()
                moveTo(9f, 3f)
                verticalLineToRelative(3.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(0.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(2f, 5.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(4.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(1.88f)
                close()
                moveTo(3f, 7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(1f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _PollOff16!!
    }

@Suppress("ObjectPropertyName")
private var _PollOff16: ImageVector? = null
