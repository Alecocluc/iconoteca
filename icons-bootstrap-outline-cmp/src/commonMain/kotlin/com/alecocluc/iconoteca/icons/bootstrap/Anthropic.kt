package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.Anthropic: ImageVector
    get() {
        if (_Anthropic != null) {
            return _Anthropic!!
        }
        _Anthropic = ImageVector.Builder(
            name = "Anthropic",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.218f, 2f)
                horizontalLineToRelative(2.402f)
                lineTo(16f, 12.987f)
                horizontalLineToRelative(-2.402f)
                close()
                moveTo(4.379f, 2f)
                horizontalLineToRelative(2.512f)
                lineToRelative(4.38f, 10.987f)
                horizontalLineTo(8.82f)
                lineToRelative(-0.895f, -2.308f)
                horizontalLineToRelative(-4.58f)
                lineToRelative(-0.896f, 2.307f)
                horizontalLineTo(0f)
                lineTo(4.38f, 2.001f)
                close()
                moveToRelative(2.755f, 6.64f)
                lineTo(5.635f, 4.777f)
                lineTo(4.137f, 8.64f)
                close()
            }
        }.build()
        return _Anthropic!!
    }

@Suppress("ObjectPropertyName")
private var _Anthropic: ImageVector? = null
