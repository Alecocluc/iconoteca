package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUp32: ImageVector
    get() {
        if (_ArrowUp32 != null) {
            return _ArrowUp32!!
        }
        _ArrowUp32 = ImageVector.Builder(
            name = "ArrowUp32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 29f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.41f)
                lineToRelative(-8.3f, 8.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(10f, -10f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(10f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineTo(17f, 6.4f)
                verticalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
            }
        }.build()
        return _ArrowUp32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp32: ImageVector? = null
