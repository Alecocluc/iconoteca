package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Gauge: ImageVector
    get() {
        if (_Gauge != null) {
            return _Gauge!!
        }
        _Gauge = ImageVector.Builder(
            name = "Gauge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.23f, 83.5f)
                arcTo(107.37f, 107.37f, 0f, false, false, 127.62f, 52f)
                curveTo(68.28f, 52.21f, 20f, 101.16f, 20f, 161.13f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(160f)
                arcTo(107.25f, 107.25f, 0f, false, false, 204.23f, 83.5f)
                close()
                moveTo(228f, 184f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(111.85f)
                lineToRelative(59.38f, -81.65f)
                arcToRelative(4f, 4f, 0f, true, false, -6.46f, -4.7f)
                lineTo(102f, 188f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(161.13f)
                arcTo(103.42f, 103.42f, 0f, false, true, 28.84f, 148f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(30.21f)
                curveTo(39.59f, 95.66f, 77.84f, 61.93f, 124f, 60.09f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(60.08f)
                arcTo(100.08f, 100.08f, 0f, false, true, 226f, 140f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(27.29f)
                arcToRelative(101.6f, 101.6f, 0f, false, true, 0.71f, 12f)
                close()
            }
        }.build()
        return _Gauge!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge: ImageVector? = null
