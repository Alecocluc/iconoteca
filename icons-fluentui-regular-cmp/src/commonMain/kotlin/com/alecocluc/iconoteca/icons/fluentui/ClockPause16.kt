package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockPause16: ImageVector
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
                curveToRelative(0.17f, -0.33f, 0.3f, -0.68f, 0.4f, -1.05f)
                arcTo(6f, 6f, 0f, true, false, 3.07f, 6.2f)
                curveToRelative(-0.37f, 0.1f, -0.72f, 0.24f, -1.05f, 0.4f)
                arcTo(7f, 7f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-0.5f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8.74f)
                arcTo(5.53f, 5.53f, 0f, false, false, 8f, 7.26f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ClockPause16!!
    }

@Suppress("ObjectPropertyName")
private var _ClockPause16: ImageVector? = null
