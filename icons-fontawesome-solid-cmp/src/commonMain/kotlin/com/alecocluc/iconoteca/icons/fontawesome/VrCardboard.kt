package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VrCardboard: ImageVector
    get() {
        if (_VrCardboard != null) {
            return _VrCardboard!!
        }
        _VrCardboard = ImageVector.Builder(
            name = "VrCardboard",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 96f)
                lineTo(64f, 96f)
                curveTo(28.7f, 96f, 0f, 124.7f, 0f, 160f)
                lineTo(0f, 352f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(117.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, -6.7f, 45.3f, -18.7f)
                lineToRelative(33.9f, -33.9f)
                curveToRelative(7.2f, -7.2f, 17.1f, -11.3f, 27.3f, -11.3f)
                reflectiveCurveToRelative(20.1f, 4.1f, 27.3f, 11.3f)
                lineToRelative(33.9f, 33.9f)
                curveToRelative(12f, 12f, 28.3f, 18.7f, 45.3f, 18.7f)
                lineTo(512f, 416f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -192f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                close()
                moveTo(80f, 240f)
                arcToRelative(64f, 64f, 0f, true, true, 128f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, -128f, 0f)
                close()
                moveToRelative(352f, -64f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
                close()
            }
        }.build()
        return _VrCardboard!!
    }

@Suppress("ObjectPropertyName")
private var _VrCardboard: ImageVector? = null
