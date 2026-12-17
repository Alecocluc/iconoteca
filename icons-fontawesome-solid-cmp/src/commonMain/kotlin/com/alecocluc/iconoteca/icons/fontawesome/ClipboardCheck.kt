package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ClipboardCheck: ImageVector
    get() {
        if (_ClipboardCheck != null) {
            return _ClipboardCheck!!
        }
        _ClipboardCheck = ImageVector.Builder(
            name = "ClipboardCheck",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveToRelative(23.7f, 0f, 44.4f, 12.9f, 55.4f, 32f)
                lineToRelative(8.6f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(8.6f, 0f)
                curveTo(83.6f, 12.9f, 104.3f, 0f, 128f, 0f)
                lineTo(256f, 0f)
                close()
                moveToRelative(26.9f, 212.6f)
                curveToRelative(-10.7f, -7.8f, -25.7f, -5.4f, -33.5f, 5.3f)
                lineToRelative(-85.6f, 117.7f)
                lineToRelative(-26.5f, -27.4f)
                curveToRelative(-9.2f, -9.5f, -24.4f, -9.8f, -33.9f, -0.6f)
                reflectiveCurveToRelative(-9.8f, 24.4f, -0.6f, 33.9f)
                lineToRelative(46.4f, 48f)
                curveToRelative(4.9f, 5.1f, 11.8f, 7.8f, 18.9f, 7.3f)
                reflectiveCurveToRelative(13.6f, -4.1f, 17.8f, -9.8f)
                lineTo(288.2f, 246.1f)
                curveToRelative(7.8f, -10.7f, 5.4f, -25.7f, -5.3f, -33.5f)
                close()
                moveTo(136f, 64f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(112f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(136f, 64f)
                close()
            }
        }.build()
        return _ClipboardCheck!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardCheck: ImageVector? = null
