package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Flame: ImageVector
    get() {
        if (_Flame != null) {
            return _Flame!!
        }
        _Flame = ImageVector.Builder(
            name = "Flame",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172.34f, 52.86f)
                arcToRelative(218.34f, 218.34f, 0f, false, false, -41.25f, -34f)
                arcToRelative(6f, 6f, 0f, false, false, -6.18f, 0f)
                arcToRelative(218.34f, 218.34f, 0f, false, false, -41.25f, 34f)
                curveTo(56.4f, 81.48f, 42f, 113f, 42f, 144f)
                arcToRelative(86f, 86f, 0f, false, false, 172f, 0f)
                curveTo(214f, 113f, 199.6f, 81.48f, 172.34f, 52.86f)
                close()
                moveTo(94f, 184f)
                curveToRelative(0f, -29.8f, 25.11f, -50.41f, 34f, -56.78f)
                curveToRelative(8.91f, 6.35f, 34f, 26.87f, 34f, 56.78f)
                arcToRelative(34.05f, 34.05f, 0f, false, true, -32.25f, 34f)
                curveToRelative(-0.59f, 0f, -1.16f, 0f, -1.75f, 0f)
                reflectiveCurveToRelative(-1.16f, 0f, -1.75f, 0f)
                arcTo(34.05f, 34.05f, 0f, false, true, 94f, 184f)
                close()
                moveToRelative(74.42f, 21.94f)
                arcTo(45.68f, 45.68f, 0f, false, false, 174f, 184f)
                curveToRelative(0f, -42.9f, -41.16f, -68.09f, -42.91f, -69.14f)
                arcToRelative(6f, 6f, 0f, false, false, -6.18f, 0f)
                curveTo(123.16f, 115.91f, 82f, 141.1f, 82f, 184f)
                arcToRelative(45.68f, 45.68f, 0f, false, false, 5.58f, 21.94f)
                arcTo(74f, 74f, 0f, false, true, 54f, 144f)
                curveToRelative(0f, -59.83f, 59.62f, -103.26f, 74f, -112.86f)
                curveToRelative(14.39f, 9.6f, 74f, 53f, 74f, 112.86f)
                arcTo(74f, 74f, 0f, false, true, 168.42f, 205.94f)
                close()
            }
        }.build()
        return _Flame!!
    }

@Suppress("ObjectPropertyName")
private var _Flame: ImageVector? = null
