package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FishSimple: ImageVector
    get() {
        if (_FishSimple != null) {
            return _FishSimple!!
        }
        _FishSimple = ImageVector.Builder(
            name = "FishSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 76f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 172f, 76f)
                close()
                moveToRelative(30.37f, 93.61f)
                curveTo(175.27f, 196.65f, 133.52f, 208.5f, 77.86f, 205f)
                quadToRelative(2.27f, 15.48f, 6f, 32.39f)
                arcToRelative(12f, 12f, 0f, true, true, -23.45f, 5.13f)
                quadToRelative(-4.56f, -20.9f, -7.05f, -39.92f)
                quadToRelative(-19f, -2.49f, -39.89f, -7.06f)
                arcToRelative(12f, 12f, 0f, false, true, 5.13f, -23.45f)
                quadToRelative(16.89f, 3.7f, 32.36f, 6f)
                curveToRelative(-3.44f, -55.64f, 8.41f, -97.37f, 35.46f, -124.48f)
                curveTo(131.65f, 8.26f, 202.93f, 20.9f, 216.76f, 23.89f)
                arcToRelative(20.1f, 20.1f, 0f, false, true, 15.35f, 15.35f)
                curveTo(235.1f, 53.07f, 247.74f, 124.35f, 202.38f, 169.6f)
                close()
                moveToRelative(-27.09f, -8.43f)
                arcToRelative(107.09f, 107.09f, 0f, false, true, -51.65f, -28.81f)
                arcTo(107.23f, 107.23f, 0f, false, true, 94.82f, 80.71f)
                curveToRelative(-16.49f, 23f, -23.08f, 56.51f, -19.7f, 100.14f)
                curveTo(118.75f, 184.24f, 152.27f, 177.66f, 175.29f, 161.17f)
                close()
                moveTo(209.16f, 46.84f)
                arcToRelative(165.65f, 165.65f, 0f, false, false, -45.47f, -2.16f)
                curveToRelative(-18.67f, 1.81f, -34.58f, 7f, -47.55f, 15.54f)
                arcToRelative(83.92f, 83.92f, 0f, false, false, 79.64f, 79.64f)
                curveToRelative(8.51f, -13f, 13.73f, -28.88f, 15.54f, -47.55f)
                arcTo(165.65f, 165.65f, 0f, false, false, 209.16f, 46.84f)
                close()
            }
        }.build()
        return _FishSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FishSimple: ImageVector? = null
