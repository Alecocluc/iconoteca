package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsCounterClockwise: ImageVector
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
            ) {
                moveTo(224f, 160f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-16.06f, -16.07f)
                curveTo(174.13f, 214.9f, 151.36f, 224f, 128f, 224f)
                curveToRelative(-42.82f, 0f, -68.58f, -25.27f, -69.66f, -26.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.3f, -11.33f)
                curveTo(70f, 186.68f, 92.16f, 208f, 128f, 208f)
                curveToRelative(23.17f, 0f, 41.92f, -10.85f, 54.92f, -21.76f)
                lineToRelative(-20.58f, -20.58f)
                arcTo(8f, 8f, 0f, false, true, 168f, 152f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 224f, 160f)
                close()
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
            }
        }.build()
        return _ArrowsCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsCounterClockwise: ImageVector? = null
