package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.ChessPawn: ImageVector
    get() {
        if (_ChessPawn != null) {
            return _ChessPawn!!
        }
        _ChessPawn = ImageVector.Builder(
            name = "ChessPawn",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, -32f)
                curveToRelative(66.3f, 0f, 120f, 53.7f, 120f, 120f)
                curveToRelative(0f, 27.6f, -9.3f, 52.9f, -24.9f, 73.2f)
                curveToRelative(9.8f, 3f, 16.9f, 12.1f, 16.9f, 22.8f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineToRelative(-0.6f, 0f)
                lineToRelative(24.6f, 160f)
                lineToRelative(53.6f, 67f)
                curveToRelative(6.7f, 8.4f, 10.4f, 18.8f, 10.4f, 29.6f)
                curveToRelative(0f, 26.2f, -21.2f, 47.4f, -47.4f, 47.4f)
                lineTo(63.4f, 512f)
                curveToRelative(-26.2f, 0f, -47.4f, -21.2f, -47.4f, -47.4f)
                curveToRelative(0f, -10.8f, 3.7f, -21.2f, 10.4f, -29.6f)
                lineToRelative(53.6f, -67f)
                lineToRelative(24.6f, -160f)
                lineToRelative(-0.6f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -10.8f, 7.1f, -19.8f, 16.9f, -22.8f)
                curveToRelative(-15.6f, -20.3f, -24.9f, -45.6f, -24.9f, -73.2f)
                curveToRelative(0f, -66.3f, 53.7f, -120f, 120f, -120f)
                close()
                moveTo(115.9f, 400f)
                lineToRelative(-51.2f, 64f)
                lineToRelative(254.7f, 0f)
                lineToRelative(-51.2f, -64f)
                lineToRelative(-152.2f, 0f)
                close()
                moveToRelative(36.2f, -184.7f)
                lineToRelative(-21f, 136.7f)
                lineToRelative(121.9f, 0f)
                lineToRelative(-21f, -136.7f)
                lineToRelative(-1.1f, -7.3f)
                lineToRelative(-77.6f, 0f)
                lineToRelative(-1.1f, 7.3f)
                close()
                moveTo(192f, 16f)
                arcToRelative(72f, 72f, 0f, true, false, 0f, 144f)
                arcToRelative(72f, 72f, 0f, true, false, 0f, -144f)
                close()
            }
        }.build()
        return _ChessPawn!!
    }

@Suppress("ObjectPropertyName")
private var _ChessPawn: ImageVector? = null
