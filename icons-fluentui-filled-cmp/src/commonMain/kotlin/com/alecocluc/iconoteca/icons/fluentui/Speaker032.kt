package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Speaker032: ImageVector
    get() {
        if (_Speaker032 != null) {
            return _Speaker032!!
        }
        _Speaker032 = ImageVector.Builder(
            name = "Speaker032",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 5.43f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.65f, -0.97f)
                lineTo(11.27f, 9.3f)
                arcToRelative(2f, 2f, 0f, false, true, -1.53f, 0.71f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(3.74f)
                arcToRelative(2f, 2f, 0f, false, true, 1.53f, 0.7f)
                lineToRelative(4.08f, 4.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.65f, -0.97f)
                verticalLineTo(5.43f)
                close()
            }
        }.build()
        return _Speaker032!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker032: ImageVector? = null
