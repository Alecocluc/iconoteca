package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PlugsConnected: ImageVector
    get() {
        if (_PlugsConnected != null) {
            return _PlugsConnected!!
        }
        _PlugsConnected = ImageVector.Builder(
            name = "PlugsConnected",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(185f, 127f)
                lineTo(127f, 185f)
                arcToRelative(24f, 24f, 0f, false, true, -33.94f, 0f)
                lineTo(71f, 162.91f)
                arcTo(24f, 24f, 0f, false, true, 71f, 129f)
                lineTo(129f, 71f)
                arcToRelative(24f, 24f, 0f, false, true, 33.94f, 0f)
                lineTo(185f, 93.09f)
                arcTo(24f, 24f, 0f, false, true, 185f, 127f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 18.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-52.4f, 52.41f)
                lineToRelative(-5.37f, -5.38f)
                arcToRelative(32.05f, 32.05f, 0f, false, false, -45.26f, 0f)
                lineTo(100f, 88.69f)
                lineToRelative(-6.34f, -6.35f)
                arcTo(8f, 8f, 0f, false, false, 82.34f, 93.66f)
                lineTo(88.69f, 100f)
                lineTo(65.37f, 123.31f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 45.26f)
                lineToRelative(5.38f, 5.37f)
                lineToRelative(-52.41f, 52.4f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(52.4f, -52.41f)
                lineToRelative(5.37f, 5.38f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, 45.26f, 0f)
                lineTo(156f, 167.31f)
                lineToRelative(6.34f, 6.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(167.31f, 156f)
                lineToRelative(23.32f, -23.31f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -45.26f)
                lineToRelative(-5.38f, -5.37f)
                lineToRelative(52.41f, -52.4f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 18.34f)
                close()
                moveToRelative(-116.29f, 161f)
                arcToRelative(16f, 16f, 0f, false, true, -22.62f, 0f)
                lineTo(76.69f, 157.25f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.62f)
                lineTo(100f, 111.31f)
                lineTo(144.69f, 156f)
                close()
                moveToRelative(57.94f, -57.94f)
                horizontalLineToRelative(0f)
                lineTo(156f, 144.69f)
                lineTo(111.31f, 100f)
                lineToRelative(23.32f, -23.31f)
                arcToRelative(16f, 16f, 0f, false, true, 22.62f, 0f)
                lineToRelative(22.06f, 22f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 22.63f)
                close()
                moveTo(88.41f, 34.53f)
                arcToRelative(8f, 8f, 0f, false, true, 15.18f, -5.06f)
                lineToRelative(8f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -15.18f, 5.06f)
                close()
                moveToRelative(-64f, 58.94f)
                arcToRelative(8f, 8f, 0f, false, true, 10.12f, -5.06f)
                lineToRelative(24f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, -5.06f, 15.18f)
                lineToRelative(-24f, -8f)
                arcTo(8f, 8f, 0f, false, true, 24.41f, 93.47f)
                close()
                moveToRelative(207.18f, 69.06f)
                arcToRelative(8f, 8f, 0f, false, true, -10.12f, 5.06f)
                lineToRelative(-24f, -8f)
                arcToRelative(8f, 8f, 0f, false, true, 5.06f, -15.18f)
                lineToRelative(24f, 8f)
                arcTo(8f, 8f, 0f, false, true, 231.59f, 162.53f)
                close()
                moveToRelative(-64f, 58.94f)
                arcToRelative(8f, 8f, 0f, false, true, -15.18f, 5.06f)
                lineToRelative(-8f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 15.18f, -5.06f)
                close()
            }
        }.build()
        return _PlugsConnected!!
    }

@Suppress("ObjectPropertyName")
private var _PlugsConnected: ImageVector? = null
