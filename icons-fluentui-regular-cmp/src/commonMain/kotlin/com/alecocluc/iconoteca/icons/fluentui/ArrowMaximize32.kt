package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMaximize32: ImageVector
    get() {
        if (_ArrowMaximize32 != null) {
            return _ArrowMaximize32!!
        }
        _ArrowMaximize32 = ImageVector.Builder(
            name = "ArrowMaximize32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(7.41f)
                lineTo(7.41f, 26f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7.59f)
                lineTo(24.59f, 6f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _ArrowMaximize32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximize32: ImageVector? = null
