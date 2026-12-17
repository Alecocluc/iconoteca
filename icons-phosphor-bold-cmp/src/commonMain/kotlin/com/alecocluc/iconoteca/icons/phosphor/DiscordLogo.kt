package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DiscordLogo: ImageVector
    get() {
        if (_DiscordLogo != null) {
            return _DiscordLogo!!
        }
        _DiscordLogo = ImageVector.Builder(
            name = "DiscordLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 136f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 108f, 136f)
                close()
                moveToRelative(56f, -16f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 164f, 120f)
                close()
                moveToRelative(76.07f, 76.56f)
                lineToRelative(-67f, 29.71f)
                arcTo(20.15f, 20.15f, 0f, false, true, 146f, 214.9f)
                lineToRelative(-8.54f, -23.13f)
                curveToRelative(-3.13f, 0.14f, -6.27f, 0.24f, -9.45f, 0.24f)
                reflectiveCurveToRelative(-6.32f, -0.1f, -9.45f, -0.24f)
                lineTo(110f, 214.9f)
                arcToRelative(20.19f, 20.19f, 0f, false, true, -27.08f, 11.37f)
                lineToRelative(-67f, -29.71f)
                arcTo(19.93f, 19.93f, 0f, false, true, 4.62f, 173.41f)
                lineTo(34.15f, 57f)
                arcTo(20f, 20f, 0f, false, true, 50.37f, 42.19f)
                lineToRelative(36.06f, -5.93f)
                arcTo(20.26f, 20.26f, 0f, false, true, 109.22f, 51.1f)
                lineToRelative(4.41f, 17.41f)
                curveToRelative(4.74f, -0.33f, 9.52f, -0.51f, 14.37f, -0.51f)
                reflectiveCurveToRelative(9.63f, 0.18f, 14.37f, 0.51f)
                lineToRelative(4.41f, -17.41f)
                arcToRelative(20.25f, 20.25f, 0f, false, true, 22.79f, -14.84f)
                lineToRelative(36.06f, 5.93f)
                arcTo(20f, 20f, 0f, false, true, 221.85f, 57f)
                lineToRelative(29.53f, 116.38f)
                arcTo(19.93f, 19.93f, 0f, false, true, 240.07f, 196.56f)
                close()
                moveTo(227.28f, 176f)
                lineTo(199.23f, 65.46f)
                lineToRelative(-30.07f, -4.94f)
                lineToRelative(-2.84f, 11.17f)
                curveToRelative(2.9f, 0.58f, 5.78f, 1.2f, 8.61f, 1.92f)
                arcToRelative(12f, 12f, 0f, true, true, -5.86f, 23.27f)
                arcTo(168.43f, 168.43f, 0f, false, false, 128f, 92f)
                arcToRelative(168.43f, 168.43f, 0f, false, false, -41.07f, 4.88f)
                arcToRelative(12f, 12f, 0f, false, true, -5.86f, -23.27f)
                curveToRelative(2.83f, -0.72f, 5.71f, -1.34f, 8.61f, -1.92f)
                lineTo(86.85f, 60.52f)
                lineTo(56.77f, 65.46f)
                lineTo(28.72f, 176f)
                lineToRelative(60.22f, 26.7f)
                lineToRelative(5f, -13.57f)
                curveToRelative(-4.37f, -0.76f, -8.67f, -1.65f, -12.88f, -2.71f)
                arcToRelative(12f, 12f, 0f, false, true, 5.86f, -23.28f)
                arcTo(168.43f, 168.43f, 0f, false, false, 128f, 168f)
                arcToRelative(168.43f, 168.43f, 0f, false, false, 41.07f, -4.88f)
                arcToRelative(12f, 12f, 0f, false, true, 5.86f, 23.28f)
                curveToRelative(-4.21f, 1.06f, -8.51f, 1.95f, -12.88f, 2.71f)
                lineToRelative(5f, 13.57f)
                close()
            }
        }.build()
        return _DiscordLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DiscordLogo: ImageVector? = null
