package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HourglassSimple: ImageVector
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
            ) {
                moveTo(211.31f, 196.69f)
                arcTo(16f, 16f, 0f, false, true, 200f, 224f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -11.32f, -27.31f)
                arcToRelative(1.59f, 1.59f, 0f, false, false, 0.13f, -0.13f)
                lineTo(116.43f, 128f)
                lineTo(44.82f, 59.44f)
                arcToRelative(1.59f, 1.59f, 0f, false, false, -0.13f, -0.13f)
                arcTo(16f, 16f, 0f, false, true, 56f, 32f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, 11.32f, 27.31f)
                arcToRelative(1.59f, 1.59f, 0f, false, false, -0.13f, 0.13f)
                lineTo(139.57f, 128f)
                lineToRelative(71.61f, 68.56f)
                arcTo(1.59f, 1.59f, 0f, false, false, 211.31f, 196.69f)
                close()
            }
        }.build()
        return _HourglassSimple!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassSimple: ImageVector? = null
