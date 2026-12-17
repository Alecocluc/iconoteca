package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpRight32: ImageVector
    get() {
        if (_ArrowUpRight32 != null) {
            return _ArrowUpRight32!!
        }
        _ArrowUpRight32 = ImageVector.Builder(
            name = "ArrowUpRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10.59f)
                lineTo(3.29f, 27.29f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.41f)
                lineTo(27f, 6.41f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(15f)
                close()
            }
        }.build()
        return _ArrowUpRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight32: ImageVector? = null
