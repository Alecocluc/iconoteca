package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HourglassSimpleMedium: ImageVector
    get() {
        if (_HourglassSimpleMedium != null) {
            return _HourglassSimpleMedium!!
        }
        _HourglassSimpleMedium = ImageVector.Builder(
            name = "HourglassSimpleMedium",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(178.13f, 80f)
                lineTo(128f, 128f)
                lineTo(77.87f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(211.18f, 196.56f)
                lineTo(139.57f, 128f)
                lineToRelative(71.61f, -68.56f)
                arcToRelative(1.59f, 1.59f, 0f, false, true, 0.13f, -0.13f)
                arcTo(16f, 16f, 0f, false, false, 200f, 32f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 44.69f, 59.31f)
                arcToRelative(1.59f, 1.59f, 0f, false, true, 0.13f, 0.13f)
                lineTo(116.43f, 128f)
                lineTo(44.82f, 196.56f)
                arcToRelative(1.59f, 1.59f, 0f, false, true, -0.13f, 0.13f)
                arcTo(16f, 16f, 0f, false, false, 56f, 224f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 11.32f, -27.31f)
                arcTo(1.59f, 1.59f, 0f, false, true, 211.18f, 196.56f)
                close()
                moveTo(56f, 48f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(0f)
                close()
                moveTo(97.79f, 88f)
                horizontalLineToRelative(60.42f)
                lineTo(128f, 116.92f)
                close()
                moveTo(200f, 48f)
                lineTo(174.92f, 72f)
                horizontalLineTo(81.08f)
                lineTo(56f, 48f)
                close()
                moveTo(56f, 208f)
                lineToRelative(64f, -61.26f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(146.74f)
                lineTo(200f, 208f)
                close()
            }
        }.build()
        return _HourglassSimpleMedium!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassSimpleMedium: ImageVector? = null
