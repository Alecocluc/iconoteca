package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockPause16: ImageVector
    get() {
        if (_ClockPause16 != null) {
            return _ClockPause16!!
        }
        _ClockPause16 = ImageVector.Builder(
            name = "ClockPause16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(3f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 9f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 9f)
                close()
                moveToRelative(3f, -9f)
                arcToRelative(7f, 7f, 0f, false, true, 0.4f, 13.99f)
                arcTo(5.47f, 5.47f, 0f, false, false, 8.74f, 8f)
                horizontalLineToRelative(2.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3.76f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -5.99f, -0.67f)
                arcTo(7f, 7f, 0f, false, true, 9f, 0f)
                close()
            }
        }.build()
        return _ClockPause16!!
    }

@Suppress("ObjectPropertyName")
private var _ClockPause16: ImageVector? = null
