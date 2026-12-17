package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Cancel: ImageVector
    get() {
        if (_Cancel != null) {
            return _Cancel!!
        }
        _Cancel = ImageVector.Builder(
            name = "Cancel",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(367.2f, 412.5f)
                lineTo(99.5f, 144.8f)
                curveToRelative(-22.4f, 31.4f, -35.5f, 69.8f, -35.5f, 111.2f)
                curveToRelative(0f, 106f, 86f, 192f, 192f, 192f)
                curveToRelative(41.5f, 0f, 79.9f, -13.1f, 111.2f, -35.5f)
                close()
                moveToRelative(45.3f, -45.3f)
                curveToRelative(22.4f, -31.4f, 35.5f, -69.8f, 35.5f, -111.2f)
                curveToRelative(0f, -106f, -86f, -192f, -192f, -192f)
                curveToRelative(-41.5f, 0f, -79.9f, 13.1f, -111.2f, 35.5f)
                lineTo(412.5f, 367.2f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
            }
        }.build()
        return _Cancel!!
    }

@Suppress("ObjectPropertyName")
private var _Cancel: ImageVector? = null
