package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRight20: ImageVector
    get() {
        if (_ArrowUpRight20 != null) {
            return _ArrowUpRight20!!
        }
        _ArrowUpRight20 = ImageVector.Builder(
            name = "ArrowUpRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineTo(5.56f)
                lineTo(4.28f, 16.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineTo(14.44f, 4.5f)
                horizontalLineToRelative(-5.7f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 3.75f)
                close()
            }
        }.build()
        return _ArrowUpRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight20: ImageVector? = null
