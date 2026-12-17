package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TrendDown: ImageVector
    get() {
        if (_TrendDown != null) {
            return _TrendDown!!
        }
        _TrendDown = ImageVector.Builder(
            name = "TrendDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(54.34f)
                lineTo(136f, 109.66f)
                lineTo(98.83f, 146.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-72f, -72f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(96f, 138.34f)
                lineToRelative(37.17f, -37.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(228f, 190.34f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _TrendDown!!
    }

@Suppress("ObjectPropertyName")
private var _TrendDown: ImageVector? = null
