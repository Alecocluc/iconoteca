package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Gauge: ImageVector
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
                moveTo(205.65f, 82.08f)
                arcTo(109.26f, 109.26f, 0f, false, false, 128f, 50f)
                horizontalLineToRelative(-0.39f)
                curveTo(67.17f, 50.21f, 18f, 100.06f, 18f, 161.13f)
                verticalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(160f)
                arcTo(109.3f, 109.3f, 0f, false, false, 205.65f, 82.08f)
                close()
                moveTo(226f, 184f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(115.78f)
                lineToRelative(57.07f, -78.47f)
                arcToRelative(6f, 6f, 0f, false, false, -9.7f, -7.06f)
                lineTo(100.94f, 186f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(161.13f)
                arcTo(102.36f, 102.36f, 0f, false, true, 30.62f, 150f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(32.71f)
                curveTo(42.6f, 96.4f, 78.53f, 64.86f, 122f, 62.19f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(62.19f)
                arcTo(98.05f, 98.05f, 0f, false, true, 223.53f, 138f)
                horizontalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(25.5f)
                curveToRelative(0.33f, 3.3f, 0.5f, 6.64f, 0.5f, 10f)
                close()
            }
        }.build()
        return _Gauge!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge: ImageVector? = null
