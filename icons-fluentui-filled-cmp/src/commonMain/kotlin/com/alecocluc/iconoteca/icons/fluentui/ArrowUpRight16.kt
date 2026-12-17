package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRight16: ImageVector
    get() {
        if (_ArrowUpRight16 != null) {
            return _ArrowUpRight16!!
        }
        _ArrowUpRight16 = ImageVector.Builder(
            name = "ArrowUpRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.56f)
                lineToRelative(-9.22f, 9.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(9.22f, -9.22f)
                horizontalLineTo(7.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 2.75f)
                close()
            }
        }.build()
        return _ArrowUpRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight16: ImageVector? = null
