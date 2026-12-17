package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Compass: ImageVector
    get() {
        if (_Compass != null) {
            return _Compass!!
        }
        _Compass = ImageVector.Builder(
            name = "Compass",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464f, 256f)
                arcToRelative(208f, 208f, 0f, true, false, -416f, 0f)
                arcToRelative(208f, 208f, 0f, true, false, 416f, 0f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(306.7f, 69.1f)
                lineTo(162.4f, 380.6f)
                curveToRelative(-19.4f, 7.5f, -38.5f, -11.6f, -31f, -31f)
                lineToRelative(55.5f, -144.3f)
                curveToRelative(3.3f, -8.5f, 9.9f, -15.1f, 18.4f, -18.4f)
                lineToRelative(144.3f, -55.5f)
                curveToRelative(19.4f, -7.5f, 38.5f, 11.6f, 31f, 31f)
                lineTo(325.1f, 306.7f)
                curveToRelative(-3.3f, 8.5f, -9.9f, 15.1f, -18.4f, 18.4f)
                close()
                moveTo(288f, 256f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
            }
        }.build()
        return _Compass!!
    }

@Suppress("ObjectPropertyName")
private var _Compass: ImageVector? = null
