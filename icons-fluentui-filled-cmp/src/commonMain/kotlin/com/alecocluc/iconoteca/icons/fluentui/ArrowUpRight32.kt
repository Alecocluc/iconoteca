package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRight32: ImageVector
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
                moveTo(15.25f, 3f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(9.48f)
                lineTo(3.37f, 26.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineTo(26.5f, 7.27f)
                verticalLineToRelative(9.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(4.25f)
                curveTo(29f, 3.56f, 28.44f, 3f, 27.75f, 3f)
                horizontalLineToRelative(-12.5f)
                close()
            }
        }.build()
        return _ArrowUpRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight32: ImageVector? = null
