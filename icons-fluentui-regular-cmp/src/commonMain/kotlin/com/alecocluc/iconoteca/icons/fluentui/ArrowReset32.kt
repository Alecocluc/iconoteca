package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowReset32: ImageVector
    get() {
        if (_ArrowReset32 != null) {
            return _ArrowReset32!!
        }
        _ArrowReset32 = ImageVector.Builder(
            name = "ArrowReset32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.7f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(5.42f, 8f)
                horizontalLineTo(17.5f)
                arcTo(10.5f, 10.5f, 0f, true, true, 7f, 18.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 8.5f, -8.5f)
                horizontalLineTo(5.41f)
                lineToRelative(3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.4f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _ArrowReset32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReset32: ImageVector? = null
