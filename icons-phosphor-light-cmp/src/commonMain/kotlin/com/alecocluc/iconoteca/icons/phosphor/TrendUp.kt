package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TrendUp: ImageVector
    get() {
        if (_TrendUp != null) {
            return _TrendUp!!
        }
        _TrendUp = ImageVector.Builder(
            name = "TrendUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 56f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(70.48f)
                lineToRelative(-85.76f, 85.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(96f, 120.49f)
                lineTo(28.24f, 188.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(72f, -72f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineTo(136f, 143.51f)
                lineTo(217.52f, 62f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 238f, 56f)
                close()
            }
        }.build()
        return _TrendUp!!
    }

@Suppress("ObjectPropertyName")
private var _TrendUp: ImageVector? = null
