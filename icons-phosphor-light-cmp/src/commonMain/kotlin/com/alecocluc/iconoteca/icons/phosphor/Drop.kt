package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Drop: ImageVector
    get() {
        if (_Drop != null) {
            return _Drop!!
        }
        _Drop = ImageVector.Builder(
            name = "Drop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172.53f, 49.06f)
                arcToRelative(252.86f, 252.86f, 0f, false, false, -41.09f, -38f)
                arcToRelative(6f, 6f, 0f, false, false, -6.88f, 0f)
                arcToRelative(252.86f, 252.86f, 0f, false, false, -41.09f, 38f)
                curveTo(56.34f, 80.26f, 42f, 113.09f, 42f, 144f)
                arcToRelative(86f, 86f, 0f, false, false, 172f, 0f)
                curveTo(214f, 113.09f, 199.66f, 80.26f, 172.53f, 49.06f)
                close()
                moveTo(128f, 218f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, -74f, -74f)
                curveToRelative(0f, -59.62f, 59f, -108.93f, 74f, -120.51f)
                curveTo(143f, 35.07f, 202f, 84.38f, 202f, 144f)
                arcTo(74.09f, 74.09f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(53.92f, -65f)
                arcTo(55.58f, 55.58f, 0f, false, true, 137f, 197.92f)
                arcToRelative(7f, 7f, 0f, false, true, -1f, 0.08f)
                arcToRelative(6f, 6f, 0f, false, true, -1f, -11.92f)
                curveToRelative(17.38f, -2.92f, 32.13f, -17.68f, 35.08f, -35.08f)
                arcToRelative(6f, 6f, 0f, true, true, 11.84f, 2f)
                close()
            }
        }.build()
        return _Drop!!
    }

@Suppress("ObjectPropertyName")
private var _Drop: ImageVector? = null
