package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TShirt: ImageVector
    get() {
        if (_TShirt != null) {
            return _TShirt!!
        }
        _TShirt = ImageVector.Builder(
            name = "TShirt",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320.2f, 112f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                lineToRelative(53.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(617.6f, 169.4f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-50.7f, 50.7f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-41.4f, -41.4f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-192f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -224f)
                lineToRelative(-41.4f, 41.4f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineTo(22.9f, 214.6f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                lineTo(141.5f, 50.7f)
                curveToRelative(12f, -12f, 28.3f, -18.7f, 45.3f, -18.7f)
                lineToRelative(53.5f, 0f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                close()
            }
        }.build()
        return _TShirt!!
    }

@Suppress("ObjectPropertyName")
private var _TShirt: ImageVector? = null
