package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WineBottle: ImageVector
    get() {
        if (_WineBottle != null) {
            return _WineBottle!!
        }
        _WineBottle = ImageVector.Builder(
            name = "WineBottle",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, -32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                curveToRelative(0f, 11.8f, -6.4f, 22.2f, -16f, 27.7f)
                lineToRelative(0f, 145.6f)
                curveToRelative(56.5f, 24.7f, 96f, 81.1f, 96f, 146.7f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 576f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 288f)
                curveToRelative(0f, -65.6f, 39.5f, -122f, 96f, -146.7f)
                lineTo(96f, -4.3f)
                curveTo(86.4f, -9.8f, 80f, -20.2f, 80f, -32f)
                close()
                moveTo(96f, 288f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(96f, 288f)
                close()
            }
        }.build()
        return _WineBottle!!
    }

@Suppress("ObjectPropertyName")
private var _WineBottle: ImageVector? = null
