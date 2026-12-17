package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Parachute: ImageVector
    get() {
        if (_Parachute != null) {
            return _Parachute!!
        }
        _Parachute = ImageVector.Builder(
            name = "Parachute",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 120f)
                arcToRelative(102f, 102f, 0f, false, false, -204f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 2.27f, 4.69f)
                lineToRelative(0.13f, 0.11f)
                lineTo(122f, 195f)
                verticalLineToRelative(23f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(195f)
                lineToRelative(93.6f, -70.2f)
                horizontalLineToRelative(0f)
                arcTo(6f, 6f, 0f, false, false, 230f, 120f)
                close()
                moveToRelative(-12.2f, -6f)
                horizontalLineTo(173.9f)
                curveToRelative(-1.3f, -42.92f, -16.5f, -68.62f, -28.43f, -82.3f)
                arcTo(90.2f, 90.2f, 0f, false, true, 217.8f, 114f)
                close()
                moveTo(128f, 31.43f)
                arcTo(77.14f, 77.14f, 0f, false, true, 143.42f, 49f)
                curveTo(157.26f, 70.08f, 161.24f, 95f, 161.89f, 114f)
                horizontalLineTo(94.11f)
                curveToRelative(1.06f, -31.88f, 10.49f, -52.86f, 18.47f, -65f)
                arcTo(76.69f, 76.69f, 0f, false, true, 128f, 31.43f)
                close()
                moveTo(157.8f, 126f)
                lineTo(128f, 179.65f)
                lineTo(98.2f, 126f)
                close()
                moveToRelative(-73.33f, 0f)
                lineToRelative(24.62f, 44.32f)
                lineTo(50f, 126f)
                close()
                moveToRelative(87.06f, 0f)
                horizontalLineTo(206f)
                lineToRelative(-59.09f, 44.32f)
                close()
                moveToRelative(-61f, -94.3f)
                curveTo(98.6f, 45.38f, 83.4f, 71.08f, 82.1f, 114f)
                horizontalLineTo(38.2f)
                arcTo(90.2f, 90.2f, 0f, false, true, 110.53f, 31.7f)
                close()
            }
        }.build()
        return _Parachute!!
    }

@Suppress("ObjectPropertyName")
private var _Parachute: ImageVector? = null
