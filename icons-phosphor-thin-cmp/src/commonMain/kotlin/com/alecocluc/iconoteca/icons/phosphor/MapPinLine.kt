package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MapPinLine: ImageVector
    get() {
        if (_MapPinLine != null) {
            return _MapPinLine!!
        }
        _MapPinLine = ImageVector.Builder(
            name = "MapPinLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 228f)
                horizontalLineTo(139.72f)
                arcTo(263.66f, 263.66f, 0f, false, false, 171f, 197.62f)
                curveToRelative(26.81f, -30.83f, 41f, -63.2f, 41f, -93.62f)
                arcToRelative(84f, 84f, 0f, false, false, -168f, 0f)
                curveToRelative(0f, 30.42f, 14.17f, 62.79f, 41f, 93.62f)
                arcTo(263.66f, 263.66f, 0f, false, false, 116.28f, 228f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(90.9f, 192.23f)
                curveTo(73.15f, 171.8f, 52f, 139.9f, 52f, 104f)
                arcToRelative(76f, 76f, 0f, false, true, 152f, 0f)
                curveToRelative(0f, 35.9f, -21.15f, 67.8f, -38.9f, 88.23f)
                arcTo(254.62f, 254.62f, 0f, false, true, 128f, 227f)
                arcTo(254.62f, 254.62f, 0f, false, true, 90.9f, 192.23f)
                close()
                moveTo(164f, 104f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 164f, 104f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 104f)
                close()
            }
        }.build()
        return _MapPinLine!!
    }

@Suppress("ObjectPropertyName")
private var _MapPinLine: ImageVector? = null
