package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TrendDown: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 136f)
                verticalLineToRelative(64f)
                horizontalLineTo(168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.06f, 128.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(200f, 156.69f)
                lineTo(141.66f, 98.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(96f, 132.69f)
                lineTo(29.66f, 66.34f)
                arcTo(8f, 8f, 0f, false, false, 18.34f, 77.66f)
                lineToRelative(72f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineTo(136f, 115.31f)
                lineTo(188.69f, 168f)
                lineToRelative(-26.35f, 26.34f)
                arcTo(8f, 8f, 0f, false, false, 168f, 208f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(136f)
                arcTo(8f, 8f, 0f, false, false, 235.06f, 128.61f)
                close()
                moveTo(224f, 192f)
                horizontalLineTo(187.31f)
                lineTo(224f, 155.31f)
                close()
            }
        }.build()
        return _TrendDown!!
    }

@Suppress("ObjectPropertyName")
private var _TrendDown: ImageVector? = null
