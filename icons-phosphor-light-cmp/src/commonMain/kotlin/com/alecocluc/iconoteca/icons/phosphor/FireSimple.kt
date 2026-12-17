package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FireSimple: ImageVector
    get() {
        if (_FireSimple != null) {
            return _FireSimple!!
        }
        _FireSimple = ImageVector.Builder(
            name = "FireSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(142.1f, 19.38f)
                arcToRelative(6f, 6f, 0f, false, false, -9.47f, 2.56f)
                lineTo(109.54f, 85.25f)
                lineTo(83.2f, 59.69f)
                arcToRelative(6f, 6f, 0f, false, false, -9f, 0.67f)
                curveTo(52.85f, 88.39f, 42f, 116.53f, 42f, 144f)
                arcToRelative(86f, 86f, 0f, false, false, 172f, 0f)
                curveTo(214f, 85.4f, 163.72f, 37.33f, 142.1f, 19.38f)
                close()
                moveTo(128f, 218f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, -74f, -74f)
                curveToRelative(0f, -23f, 8.67f, -46.87f, 25.77f, -70.91f)
                lineToRelative(28.05f, 27.22f)
                arcToRelative(6f, 6f, 0f, false, false, 9.82f, -2.25f)
                lineTo(140.93f, 34.2f)
                curveTo(163.35f, 54.16f, 202f, 95.6f, 202f, 144f)
                arcTo(74.09f, 74.09f, 0f, false, true, 128f, 218f)
                close()
            }
        }.build()
        return _FireSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FireSimple: ImageVector? = null
