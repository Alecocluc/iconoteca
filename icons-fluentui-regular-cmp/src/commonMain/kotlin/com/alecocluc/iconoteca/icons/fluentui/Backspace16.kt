package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Backspace16: ImageVector
    get() {
        if (_Backspace16 != null) {
            return _Backspace16!!
        }
        _Backspace16 = ImageVector.Builder(
            name = "Backspace16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -1.41f, 0.59f)
                lineToRelative(-3f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.82f)
                lineToRelative(3f, 3f)
                arcTo(2f, 2f, 0f, false, false, 6f, 13f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(-0.7f, 1.3f)
                arcTo(1f, 1f, 0f, false, true, 6f, 4f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.7f, -0.3f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(3f, -3f)
                close()
                moveToRelative(2.05f, 1.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(8.29f, 8f)
                lineTo(6.65f, 9.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(9f, 8.71f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(9.71f, 8f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(9f, 7.29f)
                lineTo(7.35f, 5.65f)
                close()
            }
        }.build()
        return _Backspace16!!
    }

@Suppress("ObjectPropertyName")
private var _Backspace16: ImageVector? = null
