package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Html5: ImageVector
    get() {
        if (_Html5 != null) {
            return _Html5!!
        }
        _Html5 = ImageVector.Builder(
            name = "Html5",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                lineTo(34.9f, 427.8f)
                lineTo(191.5f, 480f)
                lineTo(349.1f, 427.8f)
                lineTo(384f, 32f)
                lineTo(0f, 32f)
                close()
                moveTo(308.2f, 159.9f)
                lineToRelative(-183.8f, 0f)
                lineToRelative(4.1f, 49.4f)
                lineToRelative(175.6f, 0f)
                lineToRelative(-13.6f, 148.4f)
                lineToRelative(-97.9f, 27f)
                lineToRelative(0f, 0.3f)
                lineToRelative(-1.1f, 0f)
                lineToRelative(-98.7f, -27.3f)
                lineToRelative(-6f, -75.8f)
                lineToRelative(47.7f, 0f)
                lineToRelative(3.5f, 38.1f)
                lineToRelative(53.5f, 14.5f)
                lineToRelative(53.7f, -14.5f)
                lineToRelative(6f, -62.2f)
                lineToRelative(-166.9f, 0f)
                lineToRelative(-12.8f, -145.6f)
                lineToRelative(241.1f, 0f)
                lineToRelative(-4.4f, 47.7f)
                close()
            }
        }.build()
        return _Html5!!
    }

@Suppress("ObjectPropertyName")
private var _Html5: ImageVector? = null
