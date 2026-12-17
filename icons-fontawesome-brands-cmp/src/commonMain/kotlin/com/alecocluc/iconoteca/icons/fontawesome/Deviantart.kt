package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Deviantart: ImageVector
    get() {
        if (_Deviantart != null) {
            return _Deviantart!!
        }
        _Deviantart = ImageVector.Builder(
            name = "Deviantart",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 93.2f)
                lineToRelative(-98.2f, 179.1f)
                lineToRelative(7.4f, 9.5f)
                lineToRelative(90.8f, 0f)
                lineToRelative(0f, 127.7f)
                lineToRelative(-160.9f, 0f)
                lineToRelative(-13.5f, 9.2f)
                lineToRelative(-43.7f, 84f)
                curveToRelative(-0.3f, 0f, -8.6f, 8.6f, -9.2f, 9.2f)
                lineToRelative(-92.7f, 0f)
                lineToRelative(0f, -93.2f)
                lineToRelative(93.2f, -179.4f)
                lineToRelative(-7.4f, -9.2f)
                lineToRelative(-85.8f, 0f)
                lineToRelative(0f, -127.6f)
                lineToRelative(156f, 0f)
                lineToRelative(13.5f, -9.2f)
                lineToRelative(43.7f, -84f)
                curveToRelative(0.3f, 0f, 8.6f, -8.6f, 9.2f, -9.2f)
                lineToRelative(97.6f, 0f)
                lineToRelative(0f, 93.1f)
                close()
            }
        }.build()
        return _Deviantart!!
    }

@Suppress("ObjectPropertyName")
private var _Deviantart: ImageVector? = null
