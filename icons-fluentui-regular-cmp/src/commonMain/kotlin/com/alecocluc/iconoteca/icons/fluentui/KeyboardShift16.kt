package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyboardShift16: ImageVector
    get() {
        if (_KeyboardShift16 != null) {
            return _KeyboardShift16!!
        }
        _KeyboardShift16 = ImageVector.Builder(
            name = "KeyboardShift16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.4f, 2.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.8f, 0f)
                lineTo(3f, 8f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(4.02f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(13f)
                lineTo(8.4f, 2.2f)
                close()
                moveToRelative(-1.58f, -0.63f)
                curveToRelative(0.6f, -0.76f, 1.76f, -0.76f, 2.36f, 0f)
                lineToRelative(4.6f, 5.8f)
                arcTo(1f, 1f, 0f, false, true, 13f, 9f)
                horizontalLineToRelative(-1.97f)
                verticalLineToRelative(4f)
                arcTo(1f, 1f, 0f, false, true, 10f, 14f)
                horizontalLineTo(5.99f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.8f, -1.63f)
                lineToRelative(4.6f, -5.8f)
                close()
            }
        }.build()
        return _KeyboardShift16!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardShift16: ImageVector? = null
