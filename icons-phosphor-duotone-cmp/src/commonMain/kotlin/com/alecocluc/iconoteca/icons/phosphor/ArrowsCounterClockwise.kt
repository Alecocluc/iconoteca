package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsCounterClockwise: ImageVector
    get() {
        if (_ArrowsCounterClockwise != null) {
            return _ArrowsCounterClockwise!!
        }
        _ArrowsCounterClockwise = ImageVector.Builder(
            name = "ArrowsCounterClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(40f, 48f)
                lineTo(88f, 96f)
                horizontalLineTo(40f)
                close()
                moveTo(168f, 160f)
                lineToRelative(48f, 48f)
                verticalLineTo(160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(95.39f, 99.06f)
                arcToRelative(8f, 8f, 0f, false, false, -1.73f, -8.72f)
                lineTo(73.08f, 69.76f)
                curveTo(86.08f, 58.85f, 104.83f, 48f, 128f, 48f)
                curveToRelative(35.95f, 0f, 58.13f, 21.44f, 58.36f, 21.68f)
                arcToRelative(8f, 8f, 0f, false, false, 11.3f, -11.34f)
                curveTo(196.58f, 57.27f, 170.82f, 32f, 128f, 32f)
                curveToRelative(-23.36f, 0f, -46.13f, 9.1f, -66.28f, 26.41f)
                lineTo(45.66f, 42.34f)
                arcTo(8f, 8f, 0f, false, false, 32f, 48f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 95.39f, 99.06f)
                close()
                moveTo(48f, 88f)
                verticalLineTo(67.31f)
                lineTo(68.69f, 88f)
                close()
                moveToRelative(168f, 64f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(20.58f, 20.58f)
                curveTo(169.92f, 197.15f, 151.17f, 208f, 128f, 208f)
                curveToRelative(-35.84f, 0f, -58f, -21.32f, -58.36f, -21.67f)
                arcToRelative(8f, 8f, 0f, false, false, -11.3f, 11.33f)
                curveTo(59.42f, 198.73f, 85.18f, 224f, 128f, 224f)
                curveToRelative(23.36f, 0f, 46.13f, -9.1f, 66.28f, -26.41f)
                lineToRelative(16.06f, 16.07f)
                arcTo(8f, 8f, 0f, false, false, 224f, 208f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, false, 216f, 152f)
                close()
                moveToRelative(-8f, 36.69f)
                lineTo(187.31f, 168f)
                horizontalLineTo(208f)
                close()
            }
        }.build()
        return _ArrowsCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsCounterClockwise: ImageVector? = null
