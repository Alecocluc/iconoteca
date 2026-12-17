package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyboardShift20: ImageVector
    get() {
        if (_KeyboardShift20 != null) {
            return _KeyboardShift20!!
        }
        _KeyboardShift20 = ImageVector.Builder(
            name = "KeyboardShift20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.86f, 2.53f)
                curveToRelative(0.6f, -0.7f, 1.68f, -0.7f, 2.28f, 0f)
                lineToRelative(6.62f, 7.8f)
                arcToRelative(1f, 1f, 0f, false, true, -0.76f, 1.65f)
                horizontalLineToRelative(-3f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-5.02f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.76f, -1.65f)
                lineToRelative(6.62f, -7.8f)
                close()
                moveToRelative(1.52f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.76f, 0f)
                lineTo(3f, 10.98f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.23f, 0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5.52f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(17f)
                lineToRelative(-6.62f, -7.8f)
                close()
            }
        }.build()
        return _KeyboardShift20!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardShift20: ImageVector? = null
