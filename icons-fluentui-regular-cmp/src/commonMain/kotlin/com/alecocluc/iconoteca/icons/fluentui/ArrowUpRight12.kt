package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpRight12: ImageVector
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
                moveTo(1.15f, 10.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineTo(9.29f, 2f)
                horizontalLineTo(4.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(6.03f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(2.7f)
                lineToRelative(-8.15f, 8.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                close()
            }
        }.build()
        return _ArrowUpRight12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight12: ImageVector? = null
