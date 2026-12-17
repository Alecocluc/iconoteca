package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FishSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(201.9f, 152f)
                curveToRelative(-21.4f, 28f, -62.18f, 47.89f, -137.78f, 39.87f)
                curveTo(56.11f, 116.26f, 76f, 75.49f, 104f, 54.1f)
                curveToRelative(0f, 0.63f, 0f, 1.26f, 0f, 1.9f)
                arcToRelative(96f, 96f, 0f, false, false, 96f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 76f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 168f, 76f)
                close()
                moveToRelative(31.54f, 90.77f)
                curveToRelative(-27.06f, 27f, -69.42f, 38.35f, -126.32f, 33.95f)
                quadToRelative(2.39f, 17.84f, 6.7f, 37.57f)
                arcToRelative(8f, 8f, 0f, false, true, -6.11f, 9.52f)
                arcToRelative(7.81f, 7.81f, 0f, false, true, -1.72f, 0.19f)
                arcToRelative(8f, 8f, 0f, false, true, -7.8f, -6.29f)
                quadToRelative(-4.91f, -22.43f, -7.39f, -42.64f)
                quadToRelative(-20.2f, -2.49f, -42.61f, -7.39f)
                arcToRelative(8f, 8f, 0f, false, true, 3.42f, -15.63f)
                quadToRelative(19.71f, 4.3f, 37.54f, 6.7f)
                curveToRelative(-4.39f, -56.89f, 7f, -99.24f, 34f, -126.29f)
                curveTo(133f, 12.58f, 202.43f, 24.9f, 215.9f, 27.82f)
                arcTo(16.07f, 16.07f, 0f, false, true, 228.18f, 40.1f)
                curveTo(231.1f, 53.57f, 243.43f, 123f, 199.54f, 166.77f)
                close()
                moveToRelative(-15f, -7.89f)
                arcTo(104.12f, 104.12f, 0f, false, true, 97.13f, 71.41f)
                curveTo(75.56f, 95.76f, 67f, 133.67f, 71.42f, 184.55f)
                curveTo(122.31f, 189f, 160.22f, 180.44f, 184.57f, 158.88f)
                close()
                moveToRelative(28f, -115.39f)
                arcToRelative(167.84f, 167.84f, 0f, false, false, -49.25f, -2.78f)
                curveToRelative(-20.24f, 2f, -37.4f, 7.83f, -51.25f, 17.46f)
                arcTo(88f, 88f, 0f, false, false, 197.83f, 144f)
                curveToRelative(9.62f, -13.85f, 15.49f, -31f, 17.46f, -51.25f)
                arcTo(169f, 169f, 0f, false, false, 212.54f, 43.49f)
                close()
            }
        }.build()
        return _FishSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FishSimple: ImageVector? = null
