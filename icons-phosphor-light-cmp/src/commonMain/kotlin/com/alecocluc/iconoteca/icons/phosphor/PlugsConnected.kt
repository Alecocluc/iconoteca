package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PlugsConnected: ImageVector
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
            ) {
                moveTo(236.24f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineTo(173.94f, 73.57f)
                lineToRelative(-6.79f, -6.78f)
                arcToRelative(30f, 30f, 0f, false, false, -42.42f, 0f)
                lineTo(100f, 91.51f)
                lineToRelative(-7.76f, -7.75f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(91.51f, 100f)
                lineTo(66.79f, 124.73f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, 42.42f)
                lineToRelative(6.78f, 6.79f)
                lineTo(19.76f, 227.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(53.82f, -53.81f)
                lineToRelative(6.79f, 6.78f)
                arcToRelative(30f, 30f, 0f, false, false, 42.42f, 0f)
                lineTo(156f, 164.49f)
                lineToRelative(7.76f, 7.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(164.49f, 156f)
                lineToRelative(24.72f, -24.73f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, -42.42f)
                lineToRelative(-6.78f, -6.79f)
                lineToRelative(53.81f, -53.82f)
                arcTo(6f, 6f, 0f, false, false, 236.24f, 19.76f)
                close()
                moveToRelative(-113.45f, 161f)
                arcToRelative(18f, 18f, 0f, false, true, -25.46f, 0f)
                lineTo(75.27f, 158.67f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, -25.46f)
                lineTo(100f, 108.49f)
                lineTo(147.51f, 156f)
                close()
                moveToRelative(57.94f, -57.94f)
                lineTo(156f, 147.51f)
                lineTo(108.49f, 100f)
                lineToRelative(24.72f, -24.73f)
                arcToRelative(18f, 18f, 0f, false, true, 25.46f, 0f)
                lineToRelative(22.06f, 22.06f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, 25.46f)
                close()
                moveTo(90.31f, 33.9f)
                arcToRelative(6f, 6f, 0f, true, true, 11.38f, -3.8f)
                lineToRelative(8f, 24f)
                arcToRelative(6f, 6f, 0f, true, true, -11.38f, 3.8f)
                close()
                moveToRelative(-64f, 60.2f)
                arcToRelative(6f, 6f, 0f, false, true, 7.59f, -3.79f)
                lineToRelative(24f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, -3.8f, 11.38f)
                lineToRelative(-24f, -8f)
                arcTo(6f, 6f, 0f, false, true, 26.31f, 94.1f)
                close()
                moveToRelative(203.38f, 67.8f)
                arcToRelative(6f, 6f, 0f, false, true, -7.59f, 3.79f)
                lineToRelative(-24f, -8f)
                arcToRelative(6f, 6f, 0f, false, true, 3.8f, -11.38f)
                lineToRelative(24f, 8f)
                arcTo(6f, 6f, 0f, false, true, 229.69f, 161.9f)
                close()
                moveToRelative(-64f, 60.2f)
                arcToRelative(6f, 6f, 0f, true, true, -11.38f, 3.8f)
                lineToRelative(-8f, -24f)
                arcToRelative(6f, 6f, 0f, true, true, 11.38f, -3.8f)
                close()
            }
        }.build()
        return _PlugsConnected!!
    }

@Suppress("ObjectPropertyName")
private var _PlugsConnected: ImageVector? = null
