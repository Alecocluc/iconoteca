package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TachometerAltFast: ImageVector
    get() {
        if (_TachometerAltFast != null) {
            return _TachometerAltFast!!
        }
        _TachometerAltFast = ImageVector.Builder(
            name = "TachometerAltFast",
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
                moveTo(288f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveTo(256f, 416f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                curveToRelative(0f, -16.2f, -6f, -31.1f, -16f, -42.3f)
                lineToRelative(69.5f, -138.9f)
                curveToRelative(5.9f, -11.9f, 1.1f, -26.3f, -10.7f, -32.2f)
                reflectiveCurveToRelative(-26.3f, -1.1f, -32.2f, 10.7f)
                lineTo(261.1f, 288.2f)
                curveToRelative(-1.7f, -0.1f, -3.4f, -0.2f, -5.1f, -0.2f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                reflectiveCurveToRelative(28.7f, 64f, 64f, 64f)
                close()
                moveTo(176f, 144f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveTo(96f, 288f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveToRelative(352f, -32f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
            }
        }.build()
        return _TachometerAltFast!!
    }

@Suppress("ObjectPropertyName")
private var _TachometerAltFast: ImageVector? = null
