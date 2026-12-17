package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRight24: ImageVector
    get() {
        if (_ArrowUpRight24 != null) {
            return _ArrowUpRight24!!
        }
        _ArrowUpRight24 = ImageVector.Builder(
            name = "ArrowUpRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6.59f)
                lineTo(3.29f, 19.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineTo(19f, 6.42f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _ArrowUpRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight24: ImageVector? = null
