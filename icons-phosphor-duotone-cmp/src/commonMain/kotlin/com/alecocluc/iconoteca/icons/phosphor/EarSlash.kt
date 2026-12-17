package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.EarSlash: ImageVector
    get() {
        if (_EarSlash != null) {
            return _EarSlash!!
        }
        _EarSlash = ImageVector.Builder(
            name = "EarSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 104f)
                curveToRelative(0f, 40f, -14.44f, 72f, -48f, 112f)
                curveToRelative(-8.07f, 9.77f, -18.34f, 16f, -32f, 16f)
                arcToRelative(44f, 44f, 0f, false, true, -44f, -44f)
                curveToRelative(0f, -41.49f, -36f, -28f, -36f, -84f)
                arcToRelative(80f, 80f, 0f, false, true, 160f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineToRelative(-35f, -38.45f)
                arcTo(24f, 24f, 0f, false, true, 136f, 160f)
                arcToRelative(40.83f, 40.83f, 0f, false, true, 1.21f, -10f)
                lineTo(96f, 104.66f)
                arcTo(8f, 8f, 0f, false, true, 80f, 104f)
                arcToRelative(47.84f, 47.84f, 0f, false, true, 2.22f, -14.46f)
                lineTo(64.5f, 70f)
                arcTo(71.47f, 71.47f, 0f, false, false, 56f, 104f)
                curveToRelative(0f, 26.7f, 8.53f, 34.92f, 17.57f, 43.64f)
                curveTo(82.21f, 156f, 92f, 165.41f, 92f, 188f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                curveToRelative(10.24f, 0f, 18.45f, -4.16f, 25.83f, -13.09f)
                arcToRelative(8f, 8f, 0f, true, true, 12.34f, 10.18f)
                curveTo(155.81f, 233.64f, 143f, 240f, 128f, 240f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, -52f)
                curveToRelative(0f, -15.79f, -5.68f, -21.27f, -13.54f, -28.84f)
                curveTo(52.46f, 149.5f, 40f, 137.5f, 40f, 104f)
                arcTo(87.26f, 87.26f, 0f, false, true, 53.21f, 57.62f)
                lineTo(42.08f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                close()
                moveTo(91.09f, 42.17f)
                arcTo(72f, 72f, 0f, false, true, 200f, 104f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(88f, 88f, 0f, false, false, 82.87f, 28.44f)
                arcToRelative(8f, 8f, 0f, true, false, 8.22f, 13.73f)
                close()
                moveToRelative(69.23f, 85f)
                arcToRelative(8f, 8f, 0f, false, false, 10.78f, -3.44f)
                arcTo(41.93f, 41.93f, 0f, false, false, 176f, 104f)
                arcToRelative(48f, 48f, 0f, false, false, -63.57f, -45.42f)
                arcToRelative(8f, 8f, 0f, false, false, 5.19f, 15.14f)
                arcTo(32f, 32f, 0f, false, true, 160f, 104f)
                arcToRelative(26f, 26f, 0f, false, true, -3.12f, 12.34f)
                arcTo(8f, 8f, 0f, false, false, 160.32f, 127.12f)
                close()
            }
        }.build()
        return _EarSlash!!
    }

@Suppress("ObjectPropertyName")
private var _EarSlash: ImageVector? = null
