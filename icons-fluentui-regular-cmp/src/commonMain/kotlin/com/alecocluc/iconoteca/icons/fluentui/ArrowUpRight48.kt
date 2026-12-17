package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpRight48: ImageVector
    get() {
        if (_ArrowUpRight48 != null) {
            return _ArrowUpRight48!!
        }
        _ArrowUpRight48 = ImageVector.Builder(
            name = "ArrowUpRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.25f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(15.48f)
                lineTo(6.37f, 39.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineTo(39.5f, 10.27f)
                verticalLineToRelative(15.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(7.25f)
                curveTo(42f, 6.56f, 41.44f, 6f, 40.75f, 6f)
                horizontalLineToRelative(-18.5f)
                close()
            }
        }.build()
        return _ArrowUpRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight48: ImageVector? = null
