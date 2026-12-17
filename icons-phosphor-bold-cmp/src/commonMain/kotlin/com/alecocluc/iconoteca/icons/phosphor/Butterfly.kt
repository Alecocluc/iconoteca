package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Butterfly: ImageVector
    get() {
        if (_Butterfly != null) {
            return _Butterfly!!
        }
        _Butterfly = ImageVector.Builder(
            name = "Butterfly",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.79f, 48f)
                curveToRelative(-4.27f, -5.48f, -12.4f, -12f, -26.88f, -12f)
                curveToRelative(-17.86f, 0f, -40.5f, 11.7f, -60.57f, 31.3f)
                curveToRelative(-3f, 2.89f, -5.74f, 5.85f, -8.34f, 8.84f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(76.14f)
                curveToRelative(-2.6f, -3f, -5.38f, -6f, -8.34f, -8.84f)
                curveTo(87.59f, 47.7f, 65f, 36f, 47.09f, 36f)
                curveToRelative(-14.48f, 0f, -22.61f, 6.54f, -26.88f, 12f)
                curveTo(7f, 65f, 12f, 93.91f, 19.28f, 122.66f)
                curveToRelative(5.75f, 22.64f, 17.8f, 33f, 28.88f, 37.69f)
                arcTo(48.12f, 48.12f, 0f, false, false, 92f, 228f)
                arcToRelative(47.87f, 47.87f, 0f, false, false, 36f, -16.28f)
                arcTo(48f, 48f, 0f, false, false, 212f, 180f)
                arcToRelative(48.51f, 48.51f, 0f, false, false, -4.14f, -19.65f)
                curveToRelative(11.08f, -4.67f, 23.13f, -15f, 28.88f, -37.69f)
                curveTo(244f, 93.91f, 249f, 65f, 235.79f, 48f)
                close()
                moveTo(92f, 204f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                arcToRelative(24.36f, 24.36f, 0f, false, true, 21.31f, -24.07f)
                arcToRelative(12f, 12f, 0f, false, false, -2.64f, -23.86f)
                arcTo(47.63f, 47.63f, 0f, false, false, 65.17f, 140f)
                curveToRelative(-8.19f, -0.29f, -18f, -4.92f, -22.63f, -23.24f)
                curveToRelative(-7.41f, -29.18f, -8.55f, -47.35f, -3.39f, -54f)
                curveTo(39.74f, 62f, 41.3f, 60f, 47.09f, 60f)
                curveTo(58.3f, 60f, 75.91f, 69.83f, 90.9f, 84.47f)
                curveToRelative(15.25f, 14.9f, 25.1f, 31.86f, 25.1f, 43.2f)
                verticalLineTo(180f)
                arcTo(24f, 24f, 0f, false, true, 92f, 204f)
                close()
                moveToRelative(121.45f, -87.25f)
                curveTo(208.81f, 135.07f, 199f, 139.7f, 190.82f, 140f)
                arcToRelative(47.54f, 47.54f, 0f, false, false, -21.51f, -7.92f)
                arcToRelative(12f, 12f, 0f, true, false, -2.64f, 23.86f)
                arcTo(24.36f, 24.36f, 0f, false, true, 188f, 180f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                verticalLineTo(127.67f)
                curveToRelative(0f, -11.34f, 9.85f, -28.3f, 25.1f, -43.2f)
                curveTo(180.09f, 69.83f, 197.7f, 60f, 208.91f, 60f)
                curveToRelative(5.79f, 0f, 7.35f, 2f, 7.94f, 2.76f)
                curveTo(222f, 69.4f, 220.87f, 87.57f, 213.46f, 116.75f)
                close()
            }
        }.build()
        return _Butterfly!!
    }

@Suppress("ObjectPropertyName")
private var _Butterfly: ImageVector? = null
