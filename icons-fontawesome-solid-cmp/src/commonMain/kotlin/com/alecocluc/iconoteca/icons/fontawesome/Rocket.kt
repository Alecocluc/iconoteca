package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Rocket: ImageVector
    get() {
        if (_Rocket != null) {
            return _Rocket!!
        }
        _Rocket = ImageVector.Builder(
            name = "Rocket",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 320f)
                lineTo(24.5f, 320f)
                curveToRelative(-24.9f, 0f, -40.2f, -27.1f, -27.4f, -48.5f)
                lineTo(50f, 183.3f)
                curveTo(58.7f, 168.8f, 74.3f, 160f, 91.2f, 160f)
                lineToRelative(95f, 0f)
                curveToRelative(76.1f, -128.9f, 189.6f, -135.4f, 265.5f, -124.3f)
                curveToRelative(12.8f, 1.9f, 22.8f, 11.9f, 24.6f, 24.6f)
                curveToRelative(11.1f, 75.9f, 4.6f, 189.4f, -124.3f, 265.5f)
                lineToRelative(0f, 95f)
                curveToRelative(0f, 16.9f, -8.8f, 32.5f, -23.3f, 41.2f)
                lineToRelative(-88.2f, 52.9f)
                curveToRelative(-21.3f, 12.8f, -48.5f, -2.6f, -48.5f, -27.4f)
                lineTo(192f, 384f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-0.1f, 0f)
                close()
                moveTo(400f, 160f)
                arcToRelative(48f, 48f, 0f, true, false, -96f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 96f, 0f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
