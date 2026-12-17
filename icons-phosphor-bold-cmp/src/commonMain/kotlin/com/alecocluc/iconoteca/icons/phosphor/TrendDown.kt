package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TrendDown: ImageVector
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
                moveTo(244f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(35f)
                lineToRelative(-67f, -67f)
                lineToRelative(-31.51f, 31.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-72f, -72f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(96f, 127f)
                lineToRelative(31.51f, -31.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineTo(220f, 171f)
                verticalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _TrendDown!!
    }

@Suppress("ObjectPropertyName")
private var _TrendDown: ImageVector? = null
