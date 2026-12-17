package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LightningSlash: ImageVector
    get() {
        if (_LightningSlash != null) {
            return _LightningSlash!!
        }
        _LightningSlash = ImageVector.Builder(
            name = "LightningSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(96f, 240f)
                lineToRelative(16f, -80f)
                lineTo(48f, 136f)
                lineTo(160f, 16f)
                lineTo(144f, 96f)
                lineToRelative(64f, 24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(81.33f, 88.56f)
                lineToRelative(-39.18f, 42f)
                arcToRelative(8f, 8f, 0f, false, false, 3f, 13f)
                lineToRelative(57.63f, 21.61f)
                lineTo(88.16f, 238.43f)
                arcToRelative(8f, 8f, 0f, false, false, 13.69f, 7f)
                lineToRelative(61.86f, -66.28f)
                lineToRelative(38.37f, 42.2f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(109.37f, 214f)
                lineToRelative(10.47f, -52.38f)
                arcToRelative(8f, 8f, 0f, false, false, -5f, -9.06f)
                lineTo(62f, 132.71f)
                lineToRelative(30.12f, -32.27f)
                lineToRelative(60.78f, 66.86f)
                close()
                moveTo(108.66f, 71f)
                arcToRelative(8f, 8f, 0f, false, true, -0.39f, -11.31f)
                lineToRelative(45.88f, -49.16f)
                arcToRelative(8f, 8f, 0f, false, true, 13.69f, 7f)
                lineTo(153.18f, 90.9f)
                lineToRelative(57.63f, 21.61f)
                arcToRelative(8f, 8f, 0f, false, true, 3f, 12.95f)
                lineToRelative(-22.3f, 23.89f)
                arcToRelative(8f, 8f, 0f, false, true, -11.7f, -10.91f)
                lineTo(194f, 123.29f)
                lineToRelative(-52.8f, -19.8f)
                arcToRelative(8f, 8f, 0f, false, true, -5f, -9.06f)
                lineToRelative(10.47f, -52.38f)
                lineTo(120f, 70.62f)
                arcTo(8f, 8f, 0f, false, true, 108.66f, 71f)
                close()
            }
        }.build()
        return _LightningSlash!!
    }

@Suppress("ObjectPropertyName")
private var _LightningSlash: ImageVector? = null
