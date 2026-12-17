package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowLeft32: ImageVector
    get() {
        if (_ArrowLeft32 != null) {
            return _ArrowLeft32!!
        }
        _ArrowLeft32 = ImageVector.Builder(
            name = "ArrowLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6.41f)
                lineToRelative(8.3f, 8.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-10f, -10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(10f, -10f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, 1.4f)
                lineTo(6.4f, 15f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
            }
        }.build()
        return _ArrowLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft32: ImageVector? = null
