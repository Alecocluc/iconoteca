package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyboardShiftUppercase20: ImageVector
    get() {
        if (_KeyboardShiftUppercase20 != null) {
            return _KeyboardShiftUppercase20!!
        }
        _KeyboardShiftUppercase20 = ImageVector.Builder(
            name = "KeyboardShiftUppercase20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.14f, 2.53f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.28f, 0f)
                lineToRelative(-6.62f, 7.8f)
                arcTo(1f, 1f, 0f, false, false, 3f, 11.98f)
                horizontalLineToRelative(3f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3.02f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0.76f, -1.65f)
                lineToRelative(-6.62f, -7.8f)
                close()
                moveToRelative(-1.52f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, 0f)
                lineToRelative(6.62f, 7.8f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(15f)
                horizontalLineTo(7f)
                verticalLineToRelative(-3.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(3f)
                lineToRelative(6.62f, -7.8f)
                close()
                moveTo(6.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _KeyboardShiftUppercase20!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardShiftUppercase20: ImageVector? = null
