package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRight12: ImageVector
    get() {
        if (_ArrowUpRight12 != null) {
            return _ArrowUpRight12!!
        }
        _ArrowUpRight12 = ImageVector.Builder(
            name = "ArrowUpRight12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.22f, 10.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineTo(8.44f, 2.5f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(3.56f)
                lineToRelative(-7.22f, 7.22f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                close()
            }
        }.build()
        return _ArrowUpRight12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight12: ImageVector? = null
