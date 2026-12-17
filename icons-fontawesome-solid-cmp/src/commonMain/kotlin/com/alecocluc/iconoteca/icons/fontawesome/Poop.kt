package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Poop: ImageVector
    get() {
        if (_Poop != null) {
            return _Poop!!
        }
        _Poop = ImageVector.Builder(
            name = "Poop",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(254.4f, 6.6f)
                curveToRelative(3.5f, -4.3f, 9f, -6.5f, 14.5f, -5.7f)
                curveToRelative(46.9f, 6.3f, 83.1f, 46.5f, 83.1f, 95.1f)
                curveToRelative(0f, 11.2f, -1.9f, 22f, -5.5f, 32f)
                lineToRelative(5.5f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                curveToRelative(0f, 19.1f, -8.4f, 36.3f, -21.7f, 48f)
                lineToRelative(13.7f, 0f)
                curveToRelative(39.8f, 0f, 72f, 32.2f, 72f, 72f)
                curveToRelative(0f, 23.2f, -11f, 43.8f, -28f, 57f)
                curveToRelative(34.1f, 5.7f, 60f, 35.3f, 60f, 71f)
                curveToRelative(0f, 39.8f, -32.2f, 72f, -72f, 72f)
                lineTo(72f, 512f)
                curveToRelative(-39.8f, 0f, -72f, -32.2f, -72f, -72f)
                curveToRelative(0f, -35.7f, 25.9f, -65.3f, 60f, -71f)
                curveToRelative(-17f, -13.2f, -28f, -33.8f, -28f, -57f)
                curveToRelative(0f, -39.8f, 32.2f, -72f, 72f, -72f)
                lineToRelative(13.7f, 0f)
                curveToRelative(-13.3f, -11.7f, -21.7f, -28.9f, -21.7f, -48f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(16.2f, 0f)
                curveToRelative(44.1f, -0.1f, 79.8f, -35.9f, 79.8f, -80f)
                curveToRelative(0f, -9.2f, -1.5f, -17.9f, -4.3f, -26.1f)
                curveToRelative(-1.8f, -5.2f, -0.8f, -11.1f, 2.8f, -15.4f)
                close()
            }
        }.build()
        return _Poop!!
    }

@Suppress("ObjectPropertyName")
private var _Poop: ImageVector? = null
