package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Blender: ImageVector
    get() {
        if (_Blender != null) {
            return _Blender!!
        }
        _Blender = ImageVector.Builder(
            name = "Blender",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 56f)
                curveTo(0f, 25.1f, 25.1f, 0f, 56f, 0f)
                lineTo(437.6f, 0f)
                curveToRelative(21.3f, 0f, 36.6f, 20.3f, 30.8f, 40.8f)
                lineTo(457.1f, 80f)
                lineTo(344f, 80f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(99.4f, 0f)
                lineToRelative(-18.3f, 64f)
                lineToRelative(-81.1f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(67.4f, 0f)
                lineToRelative(-27.4f, 96f)
                lineToRelative(-256f, 0f)
                lineToRelative(-9.1f, -96f)
                lineToRelative(-62.9f, 0f)
                curveToRelative(-30.9f, 0f, -56f, -25.1f, -56f, -56f)
                lineTo(0f, 56f)
                close()
                moveTo(114.3f, 192f)
                lineTo(100.6f, 48f)
                lineTo(56f, 48f)
                curveToRelative(-4.4f, 0f, -8f, 3.6f, -8f, 8f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 4.4f, 3.6f, 8f, 8f, 8f)
                lineToRelative(58.3f, 0f)
                close()
                moveTo(136f, 384f)
                lineToRelative(240f, 0f)
                curveToRelative(22.1f, 0f, 40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 22.1f, -17.9f, 40f, -40f, 40f)
                lineToRelative(-240f, 0f)
                curveToRelative(-22.1f, 0f, -40f, -17.9f, -40f, -40f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                close()
                moveToRelative(120f, 88f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
            }
        }.build()
        return _Blender!!
    }

@Suppress("ObjectPropertyName")
private var _Blender: ImageVector? = null
