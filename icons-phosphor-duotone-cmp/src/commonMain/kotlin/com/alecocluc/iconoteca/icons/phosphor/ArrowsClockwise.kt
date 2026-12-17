package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsClockwise: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineTo(96f)
                horizontalLineTo(168f)
                close()
                moveTo(40f, 208f)
                lineToRelative(48f, -48f)
                horizontalLineTo(40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.06f, 40.61f)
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
                moveTo(208f, 88f)
                horizontalLineTo(187.31f)
                lineTo(208f, 67.31f)
                close()
                moveToRelative(-21.66f, 98.34f)
                curveToRelative(-0.21f, 0.22f, -22.07f, 21.66f, -58.34f, 21.66f)
                curveToRelative(-23.17f, 0f, -41.92f, -10.85f, -54.92f, -21.76f)
                lineToRelative(20.58f, -20.58f)
                arcTo(8f, 8f, 0f, false, false, 88f, 152f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(16.06f, -16.07f)
                curveTo(81.87f, 214.9f, 104.64f, 224f, 128f, 224f)
                curveToRelative(42.82f, 0f, 68.58f, -25.27f, 69.66f, -26.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
                moveTo(48f, 168f)
                horizontalLineTo(68.69f)
                lineTo(48f, 188.69f)
                close()
            }
        }.build()
        return _ArrowsClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsClockwise: ImageVector? = null
