package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CompactDisc: ImageVector
    get() {
        if (_CompactDisc != null) {
            return _CompactDisc!!
        }
        _CompactDisc = ImageVector.Builder(
            name = "CompactDisc",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(256f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                close()
                moveToRelative(-96f, -32f)
                arcToRelative(96f, 96f, 0f, true, false, 192f, 0f)
                arcToRelative(96f, 96f, 0f, true, false, -192f, 0f)
                close()
                moveToRelative(-56f, -16f)
                curveToRelative(0f, -32.4f, 16.3f, -66.6f, 42.8f, -93.2f)
                reflectiveCurveTo(207.6f, 104f, 240f, 104f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                curveToRelative(-47.9f, 0f, -93.7f, 23.5f, -127.1f, 56.9f)
                reflectiveCurveTo(56f, 192.1f, 56f, 240f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                close()
            }
        }.build()
        return _CompactDisc!!
    }

@Suppress("ObjectPropertyName")
private var _CompactDisc: ImageVector? = null
