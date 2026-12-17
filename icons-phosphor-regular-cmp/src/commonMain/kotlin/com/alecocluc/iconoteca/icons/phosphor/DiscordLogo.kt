package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.DiscordLogo: ImageVector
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
                moveTo(104f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 104f, 140f)
                close()
                moveToRelative(60f, -12f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 164f, 128f)
                close()
                moveToRelative(74.45f, 64.9f)
                lineToRelative(-67f, 29.71f)
                arcToRelative(16.17f, 16.17f, 0f, false, true, -21.71f, -9.1f)
                lineToRelative(-8.11f, -22f)
                quadToRelative(-6.72f, 0.45f, -13.63f, 0.46f)
                reflectiveQuadToRelative(-13.63f, -0.46f)
                lineToRelative(-8.11f, 22f)
                arcToRelative(16.18f, 16.18f, 0f, false, true, -21.71f, 9.1f)
                lineToRelative(-67f, -29.71f)
                arcToRelative(15.93f, 15.93f, 0f, false, true, -9.06f, -18.51f)
                lineTo(38f, 58f)
                arcTo(16.07f, 16.07f, 0f, false, true, 51f, 46.14f)
                lineToRelative(36.06f, -5.93f)
                arcToRelative(16.22f, 16.22f, 0f, false, true, 18.26f, 11.88f)
                lineToRelative(3.26f, 12.84f)
                quadTo(118.11f, 64f, 128f, 64f)
                reflectiveQuadToRelative(19.4f, 0.93f)
                lineToRelative(3.26f, -12.84f)
                arcToRelative(16.21f, 16.21f, 0f, false, true, 18.26f, -11.88f)
                lineTo(205f, 46.14f)
                arcTo(16.07f, 16.07f, 0f, false, true, 218f, 58f)
                lineToRelative(29.53f, 116.38f)
                arcTo(15.93f, 15.93f, 0f, false, true, 238.45f, 192.9f)
                close()
                moveTo(232f, 178.28f)
                lineTo(202.47f, 62f)
                reflectiveCurveToRelative(0f, 0f, -0.08f, 0f)
                lineTo(166.33f, 56f)
                arcToRelative(0.17f, 0.17f, 0f, false, false, -0.17f, 0f)
                lineToRelative(-2.83f, 11.14f)
                curveToRelative(5f, 0.94f, 10f, 2.06f, 14.83f, 3.42f)
                arcTo(8f, 8f, 0f, false, true, 176f, 86.31f)
                arcToRelative(8.09f, 8.09f, 0f, false, true, -2.16f, -0.3f)
                arcTo(172.25f, 172.25f, 0f, false, false, 128f, 80f)
                arcToRelative(172.25f, 172.25f, 0f, false, false, -45.84f, 6f)
                arcToRelative(8f, 8f, 0f, true, true, -4.32f, -15.4f)
                curveToRelative(4.82f, -1.36f, 9.78f, -2.48f, 14.82f, -3.42f)
                lineTo(89.83f, 56f)
                reflectiveCurveToRelative(0f, 0f, -0.12f, 0f)
                horizontalLineToRelative(0f)
                lineTo(53.61f, 61.93f)
                arcToRelative(0.17f, 0.17f, 0f, false, false, -0.09f, 0f)
                lineTo(24f, 178.33f)
                lineTo(91f, 208f)
                arcToRelative(0.23f, 0.23f, 0f, false, false, 0.22f, 0f)
                lineTo(98f, 189.72f)
                arcToRelative(173.2f, 173.2f, 0f, false, true, -20.14f, -4.32f)
                arcTo(8f, 8f, 0f, false, true, 82.16f, 170f)
                arcTo(171.85f, 171.85f, 0f, false, false, 128f, 176f)
                arcToRelative(171.85f, 171.85f, 0f, false, false, 45.84f, -6f)
                arcToRelative(8f, 8f, 0f, false, true, 4.32f, 15.41f)
                arcTo(173.2f, 173.2f, 0f, false, true, 158f, 189.72f)
                lineTo(164.75f, 208f)
                arcToRelative(0.22f, 0.22f, 0f, false, false, 0.21f, 0f)
                close()
            }
        }.build()
        return _DiscordLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DiscordLogo: ImageVector? = null
