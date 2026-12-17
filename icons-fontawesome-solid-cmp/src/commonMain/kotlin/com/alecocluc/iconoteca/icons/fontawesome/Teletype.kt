package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Teletype: ImageVector
    get() {
        if (_Teletype != null) {
            return _Teletype!!
        }
        _Teletype = ImageVector.Builder(
            name = "Teletype",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450.2f, 266.8f)
                curveToRelative(15.8f, 6.5f, 34.1f, 0.3f, 42.6f, -14.6f)
                lineToRelative(2.4f, -4.2f)
                curveToRelative(27.9f, -48.9f, 23.6f, -118.8f, -31.3f, -154.5f)
                curveToRelative(-126f, -82f, -289.6f, -82f, -415.6f, 0f)
                curveToRelative(-54.9f, 35.7f, -59.3f, 105.7f, -31.3f, 154.5f)
                lineToRelative(2.4f, 4.2f)
                curveToRelative(8.5f, 14.9f, 26.7f, 21.1f, 42.6f, 14.6f)
                lineToRelative(81.9f, -33.7f)
                curveToRelative(13.9f, -5.7f, 22.4f, -19.9f, 20.9f, -34.9f)
                lineToRelative(-5.1f, -51f)
                curveToRelative(62.5f, -21f, 130.8f, -19.9f, 192.6f, 3.3f)
                lineToRelative(-4.8f, 47.7f)
                curveToRelative(-1.5f, 15f, 7f, 29.2f, 20.9f, 34.9f)
                lineToRelative(81.9f, 33.7f)
                close()
                moveTo(32f, 352f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                close()
                moveTo(64f, 416f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveToRelative(352f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                close()
                moveTo(256f, 320f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveToRelative(64f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                close()
                moveToRelative(128f, -32f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveTo(128f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(192f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-192f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
            }
        }.build()
        return _Teletype!!
    }

@Suppress("ObjectPropertyName")
private var _Teletype: ImageVector? = null
