package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Laptop: ImageVector
    get() {
        if (_Laptop != null) {
            return _Laptop!!
        }
        _Laptop = ImageVector.Builder(
            name = "Laptop",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 32f)
                curveTo(92.7f, 32f, 64f, 60.7f, 64f, 96f)
                lineToRelative(0f, 240f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -240f)
                lineToRelative(384f, 0f)
                lineToRelative(0f, 240f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -240f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(128f, 32f)
                close()
                moveTo(19.2f, 384f)
                curveTo(8.6f, 384f, 0f, 392.6f, 0f, 403.2f)
                curveTo(0f, 445.6f, 34.4f, 480f, 76.8f, 480f)
                lineToRelative(486.4f, 0f)
                curveToRelative(42.4f, 0f, 76.8f, -34.4f, 76.8f, -76.8f)
                curveToRelative(0f, -10.6f, -8.6f, -19.2f, -19.2f, -19.2f)
                lineTo(19.2f, 384f)
                close()
            }
        }.build()
        return _Laptop!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop: ImageVector? = null
