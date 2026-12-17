package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HourglassSimple: ImageVector
    get() {
        if (_HourglassSimple != null) {
            return _HourglassSimple!!
        }
        _HourglassSimple = ImageVector.Builder(
            name = "HourglassSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(205.64f, 53.66f)
                lineTo(128f, 128f)
                lineTo(50.36f, 53.66f)
                arcTo(8f, 8f, 0f, false, true, 56f, 40f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 205.64f, 53.66f)
                close()
                moveTo(128f, 128f)
                lineTo(50.36f, 202.34f)
                arcTo(8f, 8f, 0f, false, false, 56f, 216f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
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
                moveToRelative(144f, 0f)
                lineToRelative(-72f, 68.92f)
                lineTo(56f, 48f)
                close()
                moveTo(56f, 208f)
                lineToRelative(72f, -68.92f)
                lineTo(200f, 208f)
                close()
            }
        }.build()
        return _HourglassSimple!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassSimple: ImageVector? = null
