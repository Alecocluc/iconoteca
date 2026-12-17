package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Disease: ImageVector
    get() {
        if (_Disease != null) {
            return _Disease!!
        }
        _Disease = ImageVector.Builder(
            name = "Disease",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.5f, 29.4f)
                lineTo(224f, 48f)
                curveToRelative(-20f, 30f, -53.6f, 48f, -89.7f, 48f)
                lineTo(68f, 96f)
                curveToRelative(-37.5f, 0f, -67.9f, 30.4f, -67.9f, 67.9f)
                curveToRelative(0f, 18f, 7.2f, 35.2f, 19.9f, 47.9f)
                lineToRelative(27f, 27f)
                curveToRelative(11f, 11f, 17.2f, 25.9f, 17.2f, 41.5f)
                curveToRelative(0f, 15.8f, -6.4f, 30.9f, -17.7f, 42f)
                lineTo(33.4f, 335.1f)
                curveToRelative(-11.1f, 10.8f, -17.3f, 25.7f, -17.3f, 41.2f)
                curveToRelative(0f, 36.8f, 34.1f, 64.2f, 70.1f, 56.2f)
                lineToRelative(62.3f, -13.8f)
                curveToRelative(7.7f, -1.7f, 15.7f, -2.6f, 23.6f, -2.6f)
                curveToRelative(32.8f, 0f, 64.2f, 14.6f, 85.2f, 39.8f)
                lineToRelative(30.5f, 36.6f)
                curveToRelative(10.4f, 12.4f, 25.7f, 19.6f, 41.9f, 19.6f)
                curveToRelative(30.1f, 0f, 54.5f, -24.4f, 54.5f, -54.5f)
                lineToRelative(0f, -51.2f)
                curveToRelative(0f, -41.4f, 25.4f, -78.5f, 64f, -93.5f)
                lineToRelative(22.2f, -8.6f)
                curveToRelative(25.2f, -9.8f, 41.8f, -34.1f, 41.8f, -61.1f)
                curveToRelative(0f, -26.4f, -15.9f, -50.3f, -40.3f, -60.5f)
                lineTo(429f, 164.8f)
                curveToRelative(-33.2f, -13.9f, -57.6f, -43f, -65.5f, -78.1f)
                lineToRelative(-7.9f, -35.2f)
                curveToRelative(-6.8f, -30.1f, -33.5f, -51.5f, -64.3f, -51.5f)
                curveToRelative(-22f, 0f, -42.6f, 11f, -54.8f, 29.4f)
                close()
                moveTo(160f, 192f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(32f, 96f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _Disease!!
    }

@Suppress("ObjectPropertyName")
private var _Disease: ImageVector? = null
