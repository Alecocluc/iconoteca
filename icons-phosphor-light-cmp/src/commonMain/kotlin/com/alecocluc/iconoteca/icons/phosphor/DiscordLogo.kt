package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DiscordLogo: ImageVector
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
                moveTo(102f, 140f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 102f, 140f)
                close()
                moveToRelative(62f, -10f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 164f, 130f)
                close()
                moveToRelative(73.64f, 61.08f)
                lineToRelative(-67f, 29.71f)
                arcToRelative(14.43f, 14.43f, 0f, false, true, -5.77f, 1.21f)
                arcToRelative(14.13f, 14.13f, 0f, false, true, -13.25f, -9.18f)
                lineTo(143f, 189.43f)
                curveToRelative(-4.93f, 0.37f, -9.92f, 0.58f, -15f, 0.58f)
                reflectiveCurveToRelative(-10.06f, -0.21f, -15f, -0.58f)
                lineToRelative(-8.63f, 23.39f)
                arcTo(14.13f, 14.13f, 0f, false, true, 91.13f, 222f)
                arcToRelative(14.43f, 14.43f, 0f, false, true, -5.77f, -1.21f)
                lineToRelative(-67f, -29.71f)
                arcToRelative(14f, 14f, 0f, false, true, -7.93f, -16.2f)
                lineTo(40f, 58.5f)
                arcTo(14.07f, 14.07f, 0f, false, true, 51.34f, 48.11f)
                lineTo(87.4f, 42.19f)
                arcToRelative(14.19f, 14.19f, 0f, false, true, 16f, 10.39f)
                lineToRelative(3.69f, 14.53f)
                arcToRelative(197.5f, 197.5f, 0f, false, true, 41.82f, 0f)
                lineToRelative(3.69f, -14.53f)
                arcToRelative(14.19f, 14.19f, 0f, false, true, 16f, -10.39f)
                lineToRelative(36.06f, 5.92f)
                arcTo(14.07f, 14.07f, 0f, false, true, 216f, 58.5f)
                lineToRelative(29.53f, 116.38f)
                arcTo(14f, 14f, 0f, false, true, 237.64f, 191.08f)
                close()
                moveToRelative(-3.7f, -13.25f)
                lineTo(204.41f, 61.45f)
                arcToRelative(2.08f, 2.08f, 0f, false, false, -1.7f, -1.5f)
                lineTo(166.65f, 54f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, -2.42f, 1.5f)
                lineToRelative(-3.36f, 13.24f)
                arcToRelative(169.28f, 169.28f, 0f, false, true, 16.75f, 3.76f)
                arcTo(6f, 6f, 0f, false, true, 176f, 84.31f)
                arcToRelative(5.71f, 5.71f, 0f, false, true, -1.62f, -0.23f)
                arcTo(174.26f, 174.26f, 0f, false, false, 128f, 78f)
                arcToRelative(174.26f, 174.26f, 0f, false, false, -46.38f, 6.08f)
                arcToRelative(6f, 6f, 0f, true, true, -3.24f, -11.55f)
                arcToRelative(169.28f, 169.28f, 0f, false, true, 16.75f, -3.76f)
                lineTo(91.77f, 55.53f)
                arcTo(2.12f, 2.12f, 0f, false, false, 89.35f, 54f)
                lineTo(53.29f, 60f)
                arcToRelative(2.08f, 2.08f, 0f, false, false, -1.7f, 1.5f)
                lineTo(22.06f, 177.83f)
                arcToRelative(2f, 2f, 0f, false, false, 1.16f, 2.28f)
                lineToRelative(67f, 29.7f)
                arcToRelative(2.19f, 2.19f, 0f, false, false, 1.76f, 0f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, 1.14f, -1.17f)
                lineToRelative(7.58f, -20.55f)
                arcToRelative(171.46f, 171.46f, 0f, false, true, -22.33f, -4.64f)
                arcToRelative(6f, 6f, 0f, true, true, 3.24f, -11.55f)
                arcTo(174.26f, 174.26f, 0f, false, false, 128f, 178f)
                arcToRelative(174.26f, 174.26f, 0f, false, false, 46.38f, -6.08f)
                arcToRelative(6f, 6f, 0f, true, true, 3.24f, 11.55f)
                arcToRelative(171.46f, 171.46f, 0f, false, true, -22.33f, 4.64f)
                lineToRelative(7.58f, 20.55f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, 1.14f, 1.17f)
                arcToRelative(2.19f, 2.19f, 0f, false, false, 1.76f, 0f)
                lineToRelative(67f, -29.7f)
                arcTo(2f, 2f, 0f, false, false, 233.94f, 177.83f)
                close()
            }
        }.build()
        return _DiscordLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DiscordLogo: ImageVector? = null
