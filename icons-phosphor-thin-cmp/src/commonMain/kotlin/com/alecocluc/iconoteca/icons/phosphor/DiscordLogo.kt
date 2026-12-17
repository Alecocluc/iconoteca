package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DiscordLogo: ImageVector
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
                moveTo(100f, 140f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 100f, 140f)
                close()
                moveToRelative(64f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 164f, 132f)
                close()
                moveToRelative(72.83f, 57.25f)
                lineToRelative(-67f, 29.71f)
                arcToRelative(12.36f, 12.36f, 0f, false, true, -5f, 1f)
                arcToRelative(12.13f, 12.13f, 0f, false, true, -11.38f, -7.88f)
                lineToRelative(-9.15f, -24.81f)
                curveToRelative(-5.36f, 0.45f, -10.81f, 0.69f, -16.34f, 0.69f)
                reflectiveCurveToRelative(-11f, -0.24f, -16.34f, -0.69f)
                lineToRelative(-9.15f, 24.81f)
                arcTo(12.13f, 12.13f, 0f, false, true, 91.13f, 220f)
                arcToRelative(12.36f, 12.36f, 0f, false, true, -5f, -1f)
                lineToRelative(-67f, -29.71f)
                arcToRelative(12f, 12f, 0f, false, true, -6.8f, -13.88f)
                lineTo(41.9f, 59f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 9.77f, -8.91f)
                lineToRelative(36.06f, -5.92f)
                arcToRelative(12.18f, 12.18f, 0f, false, true, 13.73f, 8.91f)
                lineToRelative(4.12f, 16.22f)
                arcToRelative(195.47f, 195.47f, 0f, false, true, 44.84f, 0f)
                lineToRelative(4.12f, -16.22f)
                arcToRelative(12.18f, 12.18f, 0f, false, true, 13.73f, -8.91f)
                lineToRelative(36.06f, 5.92f)
                arcTo(12.06f, 12.06f, 0f, false, true, 214.1f, 59f)
                lineToRelative(29.53f, 116.38f)
                arcTo(12f, 12f, 0f, false, true, 236.83f, 189.25f)
                close()
                moveToRelative(-1f, -11.91f)
                lineTo(206.35f, 61f)
                arcTo(4.07f, 4.07f, 0f, false, false, 203f, 58f)
                lineTo(167f, 52.05f)
                arcToRelative(4.15f, 4.15f, 0f, false, false, -4.69f, 3f)
                lineTo(158.4f, 70.38f)
                arcToRelative(166.74f, 166.74f, 0f, false, true, 18.68f, 4.08f)
                arcToRelative(4f, 4f, 0f, true, true, -2.16f, 7.7f)
                arcTo(176.21f, 176.21f, 0f, false, false, 128f, 76f)
                arcToRelative(176.21f, 176.21f, 0f, false, false, -46.92f, 6.16f)
                arcToRelative(4f, 4f, 0f, true, true, -2.16f, -7.7f)
                arcTo(166.74f, 166.74f, 0f, false, true, 97.6f, 70.38f)
                lineTo(93.71f, 55f)
                arcToRelative(4.15f, 4.15f, 0f, false, false, -4.69f, -3f)
                lineTo(53f, 58f)
                arcToRelative(4.07f, 4.07f, 0f, false, false, -3.31f, 3f)
                lineTo(20.12f, 177.34f)
                arcToRelative(4f, 4f, 0f, false, false, 2.29f, 4.59f)
                lineToRelative(67f, 29.71f)
                arcToRelative(4.16f, 4.16f, 0f, false, false, 3.35f, 0f)
                arcTo(4f, 4f, 0f, false, false, 95f, 209.35f)
                lineToRelative(8.45f, -22.88f)
                arcToRelative(171.49f, 171.49f, 0f, false, true, -24.53f, -4.92f)
                arcToRelative(4f, 4f, 0f, false, true, 2.16f, -7.71f)
                arcTo(176.21f, 176.21f, 0f, false, false, 128f, 180f)
                arcToRelative(176.21f, 176.21f, 0f, false, false, 46.92f, -6.16f)
                arcToRelative(4f, 4f, 0f, false, true, 2.16f, 7.71f)
                arcToRelative(171.49f, 171.49f, 0f, false, true, -24.53f, 4.92f)
                lineTo(161f, 209.35f)
                arcToRelative(4f, 4f, 0f, false, false, 2.23f, 2.32f)
                arcToRelative(4.16f, 4.16f, 0f, false, false, 3.35f, 0f)
                lineToRelative(67f, -29.71f)
                arcTo(4f, 4f, 0f, false, false, 235.88f, 177.34f)
                close()
            }
        }.build()
        return _DiscordLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DiscordLogo: ImageVector? = null
