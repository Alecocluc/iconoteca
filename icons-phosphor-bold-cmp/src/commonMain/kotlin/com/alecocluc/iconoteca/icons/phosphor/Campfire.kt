package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Campfire: ImageVector
    get() {
        if (_Campfire != null) {
            return _Campfire!!
        }
        _Campfire = ImageVector.Builder(
            name = "Campfire",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.43f, 227.63f)
                arcTo(12f, 12f, 0f, false, true, 216f, 236f)
                arcToRelative(11.81f, 11.81f, 0f, false, true, -3.64f, -0.57f)
                lineTo(128f, 208.59f)
                lineTo(43.64f, 235.43f)
                arcTo(11.86f, 11.86f, 0f, false, true, 40f, 236f)
                arcToRelative(12f, 12f, 0f, false, true, -3.64f, -23.44f)
                lineTo(88.42f, 196f)
                lineTo(36.36f, 179.43f)
                arcToRelative(12f, 12f, 0f, false, true, 7.28f, -22.87f)
                lineTo(128f, 183.4f)
                lineToRelative(84.36f, -26.84f)
                arcToRelative(12f, 12f, 0f, false, true, 7.28f, 22.87f)
                lineTo(167.58f, 196f)
                lineToRelative(52.06f, 16.56f)
                arcTo(12f, 12f, 0f, false, true, 227.43f, 227.63f)
                close()
                moveTo(64f, 108f)
                curveToRelative(0f, -50.13f, 55.35f, -84.77f, 57.71f, -86.22f)
                arcToRelative(12f, 12f, 0f, false, true, 12.58f, 0f)
                curveTo(136.65f, 23.23f, 192f, 57.87f, 192f, 108f)
                arcToRelative(64f, 64f, 0f, false, true, -128f, 0f)
                close()
                moveToRelative(64f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                curveToRelative(0f, -10.26f, -6.64f, -19f, -12f, -24.32f)
                curveToRelative(-5.36f, 5.35f, -12f, 14.06f, -12f, 24.32f)
                arcTo(12f, 12f, 0f, false, false, 128f, 148f)
                close()
                moveTo(88f, 108f)
                arcToRelative(39.74f, 39.74f, 0f, false, false, 4.85f, 19.07f)
                curveToRelative(4.67f, -24.88f, 27.42f, -40.34f, 28.49f, -41.06f)
                arcToRelative(12f, 12f, 0f, false, true, 13.32f, 0f)
                curveToRelative(1.07f, 0.72f, 23.82f, 16.18f, 28.49f, 41.06f)
                arcTo(39.74f, 39.74f, 0f, false, false, 168f, 108f)
                curveToRelative(0f, -10.34f, -3.93f, -26.74f, -22.64f, -46.18f)
                arcTo(142.75f, 142.75f, 0f, false, false, 128f, 46.6f)
                curveTo(115.36f, 56f, 88f, 79.67f, 88f, 108f)
                close()
            }
        }.build()
        return _Campfire!!
    }

@Suppress("ObjectPropertyName")
private var _Campfire: ImageVector? = null
