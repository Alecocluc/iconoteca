package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChartLineUp: ImageVector
    get() {
        if (_ChartLineUp != null) {
            return _ChartLineUp!!
        }
        _ChartLineUp = ImageVector.Builder(
            name = "ChartLineUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(161.52f)
                lineToRelative(53.76f, -53.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineTo(128f, 135.51f)
                lineTo(185.52f, 78f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(86.48f)
                lineToRelative(-61.76f, 61.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(96f, 120.49f)
                lineToRelative(-58f, 58f)
                verticalLineTo(202f)
                horizontalLineTo(224f)
                arcTo(6f, 6f, 0f, false, true, 230f, 208f)
                close()
            }
        }.build()
        return _ChartLineUp!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLineUp: ImageVector? = null
