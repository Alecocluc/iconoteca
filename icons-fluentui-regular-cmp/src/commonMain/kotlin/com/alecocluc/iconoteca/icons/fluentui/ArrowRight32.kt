package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRight32: ImageVector
    get() {
        if (_ArrowRight32 != null) {
            return _ArrowRight32!!
        }
        _ArrowRight32 = ImageVector.Builder(
            name = "ArrowRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(21.59f)
                lineToRelative(-8.3f, -8.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.4f)
                lineToRelative(10f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-10f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.4f)
                lineToRelative(8.3f, -8.3f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _ArrowRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight32: ImageVector? = null
