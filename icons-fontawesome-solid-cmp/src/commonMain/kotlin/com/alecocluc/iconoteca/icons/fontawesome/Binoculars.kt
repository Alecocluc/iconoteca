package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Binoculars: ImageVector
    get() {
        if (_Binoculars != null) {
            return _Binoculars!!
        }
        _Binoculars = ImageVector.Builder(
            name = "Binoculars",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveToRelative(64f, 96f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(32f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -59.1f)
                curveToRelative(0f, -34.6f, 9.4f, -68.6f, 27.2f, -98.3f)
                curveToRelative(13.7f, -22.8f, 22.5f, -48.2f, 25.8f, -74.6f)
                lineTo(60.5f, 156f)
                curveToRelative(2f, -16f, 15.6f, -28f, 31.8f, -28f)
                lineToRelative(99.8f, 0f)
                close()
                moveToRelative(227.8f, 0f)
                curveToRelative(16.1f, 0f, 29.8f, 12f, 31.8f, 28f)
                lineTo(459f, 216f)
                curveToRelative(3.3f, 26.4f, 12.1f, 51.8f, 25.8f, 74.6f)
                curveToRelative(17.8f, 29.7f, 27.2f, 63.7f, 27.2f, 98.3f)
                lineToRelative(0f, 59.1f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-128f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -320f)
                lineToRelative(99.8f, 0f)
                close()
                moveTo(320f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -32f)
                close()
                moveToRelative(-32f, 64f)
                lineToRelative(0f, 160f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -160f)
                lineToRelative(64f, 0f)
                close()
            }
        }.build()
        return _Binoculars!!
    }

@Suppress("ObjectPropertyName")
private var _Binoculars: ImageVector? = null
