package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle516: ImageVector
    get() {
        if (_NumberCircle516 != null) {
            return _NumberCircle516!!
        }
        _NumberCircle516 = ImageVector.Builder(
            name = "NumberCircle516",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(6f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveToRelative(1.25f, 5f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(-0.13f, 1f)
                horizontalLineToRelative(0.1f)
                curveToRelative(0.32f, 0f, 0.74f, 0f, 0.9f, 0.02f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -2.25f, 3.38f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.86f, -0.51f)
                arcTo(1.25f, 1.25f, 0f, true, false, 8.09f, 8f)
                lineTo(7.9f, 8f)
                horizontalLineTo(6.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.56f)
                lineToRelative(0.25f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7f, 5f)
                horizontalLineToRelative(2.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _NumberCircle516!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle516: ImageVector? = null
