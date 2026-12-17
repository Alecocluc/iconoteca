package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyboardShiftUppercase16: ImageVector
    get() {
        if (_KeyboardShiftUppercase16 != null) {
            return _KeyboardShiftUppercase16!!
        }
        _KeyboardShiftUppercase16 = ImageVector.Builder(
            name = "KeyboardShiftUppercase16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.82f, 1.57f)
                curveToRelative(0.6f, -0.76f, 1.76f, -0.76f, 2.36f, 0f)
                lineToRelative(4.6f, 5.8f)
                arcTo(1f, 1f, 0f, false, true, 13f, 9f)
                horizontalLineToRelative(-1.97f)
                verticalLineToRelative(2f)
                arcTo(1f, 1f, 0f, false, true, 10f, 12f)
                horizontalLineTo(5.99f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.8f, -1.63f)
                lineToRelative(4.6f, -5.8f)
                close()
                moveTo(5.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _KeyboardShiftUppercase16!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardShiftUppercase16: ImageVector? = null
