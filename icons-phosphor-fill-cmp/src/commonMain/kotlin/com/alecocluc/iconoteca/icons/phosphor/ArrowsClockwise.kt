package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsClockwise: ImageVector
    get() {
        if (_ArrowsClockwise != null) {
            return _ArrowsClockwise!!
        }
        _ArrowsClockwise = ImageVector.Builder(
            name = "ArrowsClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(197.66f, 186.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                curveTo(196.58f, 198.73f, 170.82f, 224f, 128f, 224f)
                curveToRelative(-23.36f, 0f, -46.13f, -9.1f, -66.28f, -26.41f)
                lineTo(45.66f, 213.66f)
                arcTo(8f, 8f, 0f, false, true, 32f, 208f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                lineTo(73.08f, 186.24f)
                curveTo(86.08f, 197.15f, 104.83f, 208f, 128f, 208f)
                curveToRelative(36.27f, 0f, 58.13f, -21.44f, 58.34f, -21.66f)
                arcTo(8f, 8f, 0f, false, true, 197.66f, 186.34f)
                close()
                moveToRelative(21.4f, -145.73f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(194.28f, 58.41f)
                curveTo(174.13f, 41.1f, 151.36f, 32f, 128f, 32f)
                curveTo(85.18f, 32f, 59.42f, 57.27f, 58.34f, 58.34f)
                arcTo(8f, 8f, 0f, false, false, 69.66f, 69.66f)
                curveTo(69.87f, 69.44f, 91.73f, 48f, 128f, 48f)
                curveToRelative(23.17f, 0f, 41.92f, 10.85f, 54.92f, 21.76f)
                lineTo(162.34f, 90.34f)
                arcTo(8f, 8f, 0f, false, false, 168f, 104f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 219.06f, 40.61f)
                close()
            }
        }.build()
        return _ArrowsClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsClockwise: ImageVector? = null
