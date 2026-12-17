package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VialCircleCheck: ImageVector
    get() {
        if (_VialCircleCheck != null) {
            return _VialCircleCheck!!
        }
        _VialCircleCheck = ImageVector.Builder(
            name = "VialCircleCheck",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(32f, 14.3f, 46.3f, 0f, 64f, 0f)
                lineTo(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(0f, 161.4f)
                curveToRelative(-66.1f, 30.3f, -112f, 97.1f, -112f, 174.6f)
                curveToRelative(0f, 39.7f, 12f, 76.6f, 32.7f, 107.2f)
                curveToRelative(-10.3f, 3.1f, -21.3f, 4.8f, -32.7f, 4.8f)
                curveToRelative(-61.9f, 0f, -112f, -50.1f, -112f, -112f)
                lineTo(64f, 64f)
                curveTo(46.3f, 64f, 32f, 49.7f, 32f, 32f)
                close()
                moveToRelative(96f, 32f)
                lineToRelative(0f, 128f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(-96f, 0f)
                close()
                moveToRelative(96f, 336f)
                arcToRelative(144f, 144f, 0f, true, true, 288f, 0f)
                arcToRelative(144f, 144f, 0f, true, true, -288f, 0f)
                close()
                moveToRelative(201.4f, -60.9f)
                curveToRelative(-7.1f, -5.2f, -17.2f, -3.6f, -22.4f, 3.5f)
                lineToRelative(-53f, 72.9f)
                lineToRelative(-26.8f, -26.8f)
                curveToRelative(-6.2f, -6.2f, -16.4f, -6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, 16.4f, 0f, 22.6f)
                lineToRelative(40f, 40f)
                curveToRelative(3.3f, 3.3f, 7.9f, 5f, 12.6f, 4.6f)
                reflectiveCurveToRelative(8.9f, -2.8f, 11.7f, -6.5f)
                lineToRelative(64f, -88f)
                curveToRelative(5.2f, -7.1f, 3.6f, -17.2f, -3.5f, -22.3f)
                close()
            }
        }.build()
        return _VialCircleCheck!!
    }

@Suppress("ObjectPropertyName")
private var _VialCircleCheck: ImageVector? = null
