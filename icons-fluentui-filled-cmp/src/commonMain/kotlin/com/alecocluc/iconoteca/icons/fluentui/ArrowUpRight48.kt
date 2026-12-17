package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRight48: ImageVector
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
                moveTo(22.5f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(14.38f)
                lineTo(6.44f, 39.44f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.12f, 2.12f)
                lineTo(39f, 11.12f)
                verticalLineTo(25.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-18f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-18f)
                close()
            }
        }.build()
        return _ArrowUpRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight48: ImageVector? = null
